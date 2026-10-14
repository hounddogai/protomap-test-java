package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnThresholdRegionLengthRule(
        int maxLength) implements RollingStatutoryReturnThresholdRule {
    @Override
    public List<String> check(RollingStatutoryReturnThreshold item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
