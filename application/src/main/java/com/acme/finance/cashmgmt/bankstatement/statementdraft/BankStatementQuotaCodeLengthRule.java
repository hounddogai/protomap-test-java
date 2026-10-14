package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementQuotaCodeLengthRule(int maxLength) implements BankStatementQuotaRule {
    @Override
    public List<String> check(BankStatementQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
