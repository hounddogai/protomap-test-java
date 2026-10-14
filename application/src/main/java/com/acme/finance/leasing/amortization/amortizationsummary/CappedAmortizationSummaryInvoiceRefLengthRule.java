package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record CappedAmortizationSummaryInvoiceRefLengthRule(int maxLength) implements CappedAmortizationSummaryRule {
    @Override
    public List<String> check(CappedAmortizationSummary item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
