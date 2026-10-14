package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record FallbackDriverTargetCodeLengthRule(int maxLength) implements FallbackDriverTargetRule {
    @Override
    public List<String> check(FallbackDriverTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
