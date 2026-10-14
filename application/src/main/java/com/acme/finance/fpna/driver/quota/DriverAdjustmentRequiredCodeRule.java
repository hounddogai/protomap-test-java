package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;

public record DriverAdjustmentRequiredCodeRule(String message) implements DriverAdjustmentRule {
    @Override
    public List<String> check(DriverAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
