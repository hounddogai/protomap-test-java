package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record RenewalSummaryNameLengthRule(int maxLength) implements RenewalSummaryRule {
    @Override
    public List<String> check(RenewalSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
