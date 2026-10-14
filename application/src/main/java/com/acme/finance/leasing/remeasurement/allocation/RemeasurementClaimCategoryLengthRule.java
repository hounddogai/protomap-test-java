package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementClaimCategoryLengthRule(int maxLength) implements RemeasurementClaimRule {
    @Override
    public List<String> check(RemeasurementClaim item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
