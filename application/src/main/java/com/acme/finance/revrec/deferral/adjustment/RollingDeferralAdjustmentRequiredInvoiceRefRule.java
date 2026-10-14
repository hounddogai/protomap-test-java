package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingDeferralAdjustmentRequiredInvoiceRefRule(String message) implements RollingDeferralAdjustmentRule {
    @Override
    public List<String> check(RollingDeferralAdjustment item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
