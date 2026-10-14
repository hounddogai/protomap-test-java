package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.List;

public record FallbackReceiptQuotaRequiredCodeRule(String message) implements FallbackReceiptQuotaRule {
    @Override
    public List<String> check(FallbackReceiptQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
