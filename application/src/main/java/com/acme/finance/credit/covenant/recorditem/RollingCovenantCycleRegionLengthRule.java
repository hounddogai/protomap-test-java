package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantCycleRegionLengthRule(int maxLength) implements RollingCovenantCycleRule {
    @Override
    public List<String> check(RollingCovenantCycle item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
