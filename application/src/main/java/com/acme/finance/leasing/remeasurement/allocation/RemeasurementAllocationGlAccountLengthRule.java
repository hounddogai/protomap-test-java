package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAllocationGlAccountLengthRule(int maxLength) implements RemeasurementAllocationRule {
    @Override
    public List<String> check(RemeasurementAllocation item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
