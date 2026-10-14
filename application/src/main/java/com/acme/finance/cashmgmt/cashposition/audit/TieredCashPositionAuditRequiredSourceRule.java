package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public record TieredCashPositionAuditRequiredSourceRule(String message) implements TieredCashPositionAuditRule {
    @Override
    public List<String> check(TieredCashPositionAudit item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
