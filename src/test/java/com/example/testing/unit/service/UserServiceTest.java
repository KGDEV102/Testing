package com.example.testing.unit.service;

import org.apache.catalina.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User mockUser;

    @BeforeEach
    void setUp() {
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("KG");
        mockUser.setEmail("kgdev.tech@gmail.com");
        mockUser.setKeyCloakId("kc-123");
    }
    @Test
    void testGetAllUsers_ShouldReturnList(){
        //GIVEN
        when(userRepository.findAll())
                .thenReturn(List.of(mockUser));
        //WHEN
        List<User> result = userService.getAllUsers();

        //THEN
        assertEquals(1,result.size());
        assertEquals("KG",result.get(0).getName());

        //AND
        verify(userRepository,times(1).findAll());

    }
    @Test
    void testGetUserById_ShouldReturnUser(){
        when(userRepository.findById(1L)).thenReturn(mockUser);
        User result = userService.findById(1L);
        assertEquals("KG",result.getName());

        verify(userRepository.times(1).findById(1L));
    }

    @Test
    void testGetUserById_ShouldThrowIfNotFound(){
        when(userRepository.findById(11L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class,()->userService.getUserById(11L));

        verify(userRepository.times(1).findById(11L));
    }
}
