package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record LegacyCashPositionQuotaRequiredCodeRule(String message) implements LegacyCashPositionQuotaRule {
    @Override
    public List<String> check(LegacyCashPositionQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
