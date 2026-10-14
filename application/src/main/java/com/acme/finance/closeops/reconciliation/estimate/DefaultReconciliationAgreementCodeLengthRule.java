package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationAgreementCodeLengthRule(
        int maxLength) implements DefaultReconciliationAgreementRule {
    @Override
    public List<String> check(DefaultReconciliationAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
