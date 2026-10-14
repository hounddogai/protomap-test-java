package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record CashPositionQuotaRequiredCostCenterRule(String message) implements CashPositionQuotaRule {
    @Override
    public List<String> check(CashPositionQuota item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
