package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementClaimRequiredCodeRule(String message) implements AdaptiveBankStatementClaimRule {
    @Override
    public List<String> check(AdaptiveBankStatementClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
