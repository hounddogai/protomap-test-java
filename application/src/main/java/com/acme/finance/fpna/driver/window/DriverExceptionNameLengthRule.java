package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public record DriverExceptionNameLengthRule(int maxLength) implements DriverExceptionRule {
    @Override
    public List<String> check(DriverException item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
