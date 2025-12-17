package api.endpoints;

/* swagger URL--https://petstore.swagger.io
 * Create user(post) URL-https://petstore.swagger.io/v2/user/createWithList
 * get user(get)=https://petstore.swagger.io/v2/user/{username}
 * Update user(put)=https://petstore.swagger.io/v2/user/{username}
 * Delete user(delete)=https://petstore.swagger.io/v2/user/{username}
 */

public class Routes {
	
	public static String base_url="https://petstore.swagger.io/v2";
	
	//User module
	
	public static String post_url=base_url+"/user";
	public static String get_url=base_url+"/user/{username}";
	public static String put_url=base_url+"/user/{username}";
	public static String delete_url=base_url+"/user/{username}";
	
	//Store module
	//here we need to create store module all apis
	
	//Pet module
		//here we need to create pet module all apis
	
	

}
