package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public record CashPositionPolicyArchivedGuardRule(double limit) implements CashPositionPolicyRule {
    @Override
    public List<String> check(CashPositionPolicy item) {
        if (item.isArchived() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while archived", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
