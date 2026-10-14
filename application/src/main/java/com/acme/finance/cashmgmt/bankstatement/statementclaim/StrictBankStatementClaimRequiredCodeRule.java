package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementClaimRequiredCodeRule(String message) implements StrictBankStatementClaimRule {
    @Override
    public List<String> check(StrictBankStatementClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
