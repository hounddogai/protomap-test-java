package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record FallbackCashPositionQuotaCodeLengthRule(int maxLength) implements FallbackCashPositionQuotaRule {
    @Override
    public List<String> check(FallbackCashPositionQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
