package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementAgreementRequiredNameRule(String message) implements BankStatementAgreementRule {
    @Override
    public List<String> check(BankStatementAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
