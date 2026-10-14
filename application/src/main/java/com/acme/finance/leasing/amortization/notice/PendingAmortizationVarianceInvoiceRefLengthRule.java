package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public record PendingAmortizationVarianceInvoiceRefLengthRule(
        int maxLength) implements PendingAmortizationVarianceRule {
    @Override
    public List<String> check(PendingAmortizationVariance item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
