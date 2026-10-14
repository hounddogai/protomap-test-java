package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public record DriverCycleLabelLengthRule(int maxLength) implements DriverCycleRule {
    @Override
    public List<String> check(DriverCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
