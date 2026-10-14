package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;

public record DriverAdjustmentRequiredChecksumRule(String message) implements DriverAdjustmentRule {
    @Override
    public List<String> check(DriverAdjustment item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
