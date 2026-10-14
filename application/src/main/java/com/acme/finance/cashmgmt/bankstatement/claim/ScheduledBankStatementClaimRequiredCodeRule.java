package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBankStatementClaimRequiredCodeRule(String message) implements ScheduledBankStatementClaimRule {
    @Override
    public List<String> check(ScheduledBankStatementClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
