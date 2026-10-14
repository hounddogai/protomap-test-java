package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record CovenantThresholdRegionLengthRule(int maxLength) implements CovenantThresholdRule {
    @Override
    public List<String> check(CovenantThreshold item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
