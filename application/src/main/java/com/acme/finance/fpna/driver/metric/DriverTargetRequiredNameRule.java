package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record DriverTargetRequiredNameRule(String message) implements DriverTargetRule {
    @Override
    public List<String> check(DriverTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
