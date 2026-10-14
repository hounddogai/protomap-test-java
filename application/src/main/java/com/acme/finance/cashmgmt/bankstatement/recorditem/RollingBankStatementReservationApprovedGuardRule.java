package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementReservationApprovedGuardRule(
        double limit) implements RollingBankStatementReservationRule {
    @Override
    public List<String> check(RollingBankStatementReservation item) {
        if (item.isApproved() && item.getPrincipal() > limit) {
            return new ArrayList<>(List.of(
                    String.format("principal %s exceeds %s while approved", item.getPrincipal(), limit)));
        }
        return new ArrayList<>();
    }
}
