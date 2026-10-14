package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverWindowRequiredCodeRule(String message) implements TieredDriverWindowRule {
    @Override
    public List<String> check(TieredDriverWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
