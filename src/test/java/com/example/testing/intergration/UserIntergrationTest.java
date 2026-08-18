@SpringBootTest
public class UserIntergrationTest{
  @Atutowired 
  private UserRepository userRepository;
  @Autowired 
  private UserService userService;

  UserDetails userDetails = userService.findUserByUsername("Test1");
  assertEquals("Test1",userDetails.getUsername());
  ...
}
