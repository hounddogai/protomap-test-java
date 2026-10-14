package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.List;

public record ExposureQuotaLabelLengthRule(int maxLength) implements ExposureQuotaRule {
    @Override
    public List<String> check(ExposureQuota item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
