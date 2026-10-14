package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementClaimStartsAtRangeRule(int min, int max) implements StrictBankStatementClaimRule {
    @Override
    public List<String> check(StrictBankStatementClaim item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
