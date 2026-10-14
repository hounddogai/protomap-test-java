package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public record BankStatementClaimApprovedGuardRule(int limit) implements BankStatementClaimRule {
    @Override
    public List<String> check(BankStatementClaim item) {
        if (item.isApproved() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("limit %s exceeds %s while approved", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
