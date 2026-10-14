package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitClaimRequiredInvoiceRefRule(String message) implements DefaultSpendLimitClaimRule {
    @Override
    public List<String> check(DefaultSpendLimitClaim item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
