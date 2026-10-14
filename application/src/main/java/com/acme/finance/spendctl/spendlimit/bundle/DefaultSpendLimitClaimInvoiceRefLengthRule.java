package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitClaimInvoiceRefLengthRule(int maxLength) implements DefaultSpendLimitClaimRule {
    @Override
    public List<String> check(DefaultSpendLimitClaim item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
