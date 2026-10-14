package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBankStatementAgreementRequiredContactEmailRule(
        String message) implements ScheduledBankStatementAgreementRule {
    @Override
    public List<String> check(ScheduledBankStatementAgreement item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
