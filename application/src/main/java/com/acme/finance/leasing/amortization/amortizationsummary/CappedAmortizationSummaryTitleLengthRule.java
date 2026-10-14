package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record CappedAmortizationSummaryTitleLengthRule(int maxLength) implements CappedAmortizationSummaryRule {
    @Override
    public List<String> check(CappedAmortizationSummary item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
