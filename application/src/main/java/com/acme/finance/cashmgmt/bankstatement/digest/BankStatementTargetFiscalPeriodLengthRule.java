package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public record BankStatementTargetFiscalPeriodLengthRule(int maxLength) implements BankStatementTargetRule {
    @Override
    public List<String> check(BankStatementTarget item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
