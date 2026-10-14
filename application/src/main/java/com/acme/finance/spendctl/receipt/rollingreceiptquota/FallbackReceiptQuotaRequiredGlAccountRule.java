package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.List;

public record FallbackReceiptQuotaRequiredGlAccountRule(String message) implements FallbackReceiptQuotaRule {
    @Override
    public List<String> check(FallbackReceiptQuota item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
