package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record BankStatementAuditApprovedGuardRule(double limit) implements BankStatementAuditRule {
    @Override
    public List<String> check(BankStatementAudit item) {
        if (item.isApproved() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while approved", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
