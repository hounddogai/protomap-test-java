package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAuditRequiredPhoneRule(String message) implements CashPositionAuditRule {
    @Override
    public List<String> check(CashPositionAudit item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
