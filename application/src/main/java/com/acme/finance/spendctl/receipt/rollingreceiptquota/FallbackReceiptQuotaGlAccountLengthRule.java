package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.List;

public record FallbackReceiptQuotaGlAccountLengthRule(int maxLength) implements FallbackReceiptQuotaRule {
    @Override
    public List<String> check(FallbackReceiptQuota item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
