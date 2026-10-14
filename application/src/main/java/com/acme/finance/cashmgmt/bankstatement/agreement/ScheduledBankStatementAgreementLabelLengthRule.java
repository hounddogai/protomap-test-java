package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBankStatementAgreementLabelLengthRule(
        int maxLength) implements ScheduledBankStatementAgreementRule {
    @Override
    public List<String> check(ScheduledBankStatementAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
