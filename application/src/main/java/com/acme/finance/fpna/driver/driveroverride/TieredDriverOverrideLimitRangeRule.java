package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverOverrideLimitRangeRule(int min, int max) implements TieredDriverOverrideRule {
    @Override
    public List<String> check(TieredDriverOverride item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
