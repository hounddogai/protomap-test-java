package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;

public record RegionalFilingBaselineNameLengthRule(int maxLength) implements RegionalFilingBaselineRule {
    @Override
    public List<String> check(RegionalFilingBaseline item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
