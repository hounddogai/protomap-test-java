package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementClaimRequiredTitleRule(String message) implements AdaptiveBankStatementClaimRule {
    @Override
    public List<String> check(AdaptiveBankStatementClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
