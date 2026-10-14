package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementQuotaRequiredUnitRule(String message) implements AdaptiveBankStatementQuotaRule {
    @Override
    public List<String> check(AdaptiveBankStatementQuota item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
