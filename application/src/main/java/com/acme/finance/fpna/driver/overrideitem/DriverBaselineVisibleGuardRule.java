package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record DriverBaselineVisibleGuardRule(int limit) implements DriverBaselineRule {
    @Override
    public List<String> check(DriverBaseline item) {
        if (item.isVisible() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(String.format("limit %s exceeds %s while visible", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
