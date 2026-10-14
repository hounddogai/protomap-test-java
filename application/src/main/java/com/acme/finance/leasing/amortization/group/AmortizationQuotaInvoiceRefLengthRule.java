package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public record AmortizationQuotaInvoiceRefLengthRule(int maxLength) implements AmortizationQuotaRule {
    @Override
    public List<String> check(AmortizationQuota item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
