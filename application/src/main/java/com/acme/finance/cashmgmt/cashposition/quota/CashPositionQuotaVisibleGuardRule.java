package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record CashPositionQuotaVisibleGuardRule(double limit) implements CashPositionQuotaRule {
    @Override
    public List<String> check(CashPositionQuota item) {
        if (item.isVisible() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while visible", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
