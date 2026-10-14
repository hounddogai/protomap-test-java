package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusCycleCodeLengthRule(int maxLength) implements GlobalNexusCycleRule {
    @Override
    public List<String> check(GlobalNexusCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
