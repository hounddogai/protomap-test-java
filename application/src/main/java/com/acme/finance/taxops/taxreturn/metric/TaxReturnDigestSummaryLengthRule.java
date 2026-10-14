package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnDigestSummaryLengthRule(int maxLength) implements TaxReturnDigestRule {
    @Override
    public List<String> check(TaxReturnDigest item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
