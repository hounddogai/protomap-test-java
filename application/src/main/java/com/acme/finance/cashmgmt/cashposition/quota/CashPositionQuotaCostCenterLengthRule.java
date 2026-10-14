package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record CashPositionQuotaCostCenterLengthRule(int maxLength) implements CashPositionQuotaRule {
    @Override
    public List<String> check(CashPositionQuota item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
