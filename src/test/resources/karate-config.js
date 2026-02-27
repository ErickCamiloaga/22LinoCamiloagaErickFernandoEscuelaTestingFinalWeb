function fn() {
    var config = {};
    config.baseUrl = 'https://www.saucedemo.com';
    config.credentials = read('classpath:config/credentials.json');
    return config;
}