package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureQuotaLabelLengthRule(int maxLength) implements TieredExposureQuotaRule {
    @Override
    public List<String> check(TieredExposureQuota item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
