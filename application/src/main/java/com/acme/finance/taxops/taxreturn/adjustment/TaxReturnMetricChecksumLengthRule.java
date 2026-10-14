package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnMetricChecksumLengthRule(int maxLength) implements TaxReturnMetricRule {
    @Override
    public List<String> check(TaxReturnMetric item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
