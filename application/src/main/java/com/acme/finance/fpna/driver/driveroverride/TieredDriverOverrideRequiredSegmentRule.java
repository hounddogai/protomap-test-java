package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverOverrideRequiredSegmentRule(String message) implements TieredDriverOverrideRule {
    @Override
    public List<String> check(TieredDriverOverride item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
