package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverBaselineCodeLengthRule(int maxLength) implements TieredDriverBaselineRule {
    @Override
    public List<String> check(TieredDriverBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
