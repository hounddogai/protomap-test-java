package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record ReceiptQuotaRequiredPhoneRule(String message) implements ReceiptQuotaRule {
    @Override
    public List<String> check(ReceiptQuota item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
