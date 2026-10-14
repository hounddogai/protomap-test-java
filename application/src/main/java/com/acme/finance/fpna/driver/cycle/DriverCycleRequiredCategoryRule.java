package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public record DriverCycleRequiredCategoryRule(String message) implements DriverCycleRule {
    @Override
    public List<String> check(DriverCycle item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
