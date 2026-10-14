package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureAssignmentCurrencyLengthRule(int maxLength) implements TieredExposureAssignmentRule {
    @Override
    public List<String> check(TieredExposureAssignment item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
