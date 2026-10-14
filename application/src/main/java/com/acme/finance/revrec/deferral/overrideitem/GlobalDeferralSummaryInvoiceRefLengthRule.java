package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralSummaryInvoiceRefLengthRule(int maxLength) implements GlobalDeferralSummaryRule {
    @Override
    public List<String> check(GlobalDeferralSummary item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
