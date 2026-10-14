package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementQuotaRequiredNameRule(String message) implements AdaptiveBankStatementQuotaRule {
    @Override
    public List<String> check(AdaptiveBankStatementQuota item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
