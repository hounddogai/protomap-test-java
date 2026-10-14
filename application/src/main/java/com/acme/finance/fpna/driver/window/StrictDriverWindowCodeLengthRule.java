package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverWindowCodeLengthRule(int maxLength) implements StrictDriverWindowRule {
    @Override
    public List<String> check(StrictDriverWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
