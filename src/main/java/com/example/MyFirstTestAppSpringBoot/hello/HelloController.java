package com.example.MyFirstTestAppSpringBoot.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    private static List<String> stringList = new ArrayList<>();
    private static Map<Integer, String> stringMap = new HashMap<>();

    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam String s) {
        if (stringList == null) {
            stringList = new ArrayList<>();
        }
        stringList.add(s);
        return "Добавлено в ArrayList: " + s;
    }

    @GetMapping("/show-array")
    public List<String> showArrayList() {
        return stringList != null ? stringList : new ArrayList<>();
    }

    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam String s) {
        if (stringMap == null) {
            stringMap = new HashMap<>();
        }
        int nextKey = stringMap.size();
        stringMap.put(nextKey, s);
        return "Добавлено в HashMap под ключом " + nextKey + ": " + s;
    }

    @GetMapping("/show-map")
    public Map<Integer, String> showHashMap() {
        return stringMap != null ? stringMap : new HashMap<>();
    }

    @GetMapping("/show-all-lenght")
    public String showAllLength() {
        int listSize = stringList != null ? stringList.size() : 0;
        int mapSize = stringMap != null ? stringMap.size() : 0;
        return "ArrayList size: " + listSize + ", HashMap size: " + mapSize;
    }
}
