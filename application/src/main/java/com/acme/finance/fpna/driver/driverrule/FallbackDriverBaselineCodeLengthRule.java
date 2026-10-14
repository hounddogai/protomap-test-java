package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public record FallbackDriverBaselineCodeLengthRule(int maxLength) implements FallbackDriverBaselineRule {
    @Override
    public List<String> check(FallbackDriverBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
