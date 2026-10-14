package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public record TieredCashPositionAuditTitleLengthRule(int maxLength) implements TieredCashPositionAuditRule {
    @Override
    public List<String> check(TieredCashPositionAudit item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
