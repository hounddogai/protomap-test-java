package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBankStatementAgreementCodeLengthRule(
        int maxLength) implements ScheduledBankStatementAgreementRule {
    @Override
    public List<String> check(ScheduledBankStatementAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
