package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class DefaultReconciliationAgreementRules {
    private DefaultReconciliationAgreementRules() {}

    public static DefaultReconciliationAgreementValidator defaultDefaultReconciliationAgreementValidator() {
        return new DefaultReconciliationAgreementValidator(
                new ArrayList<>(List.of(
                        new DefaultReconciliationAgreementRequiredLocaleRule("default reconciliation agreement needs a value"),
                        new DefaultReconciliationAgreementApprovalLimitRangeRule(1.5, 1818.4),
                        new DefaultReconciliationAgreementAllowedCategoryRule(new ArrayList<>()),
                        new DefaultReconciliationAgreementCodeLengthRule(120),
                        new DefaultReconciliationAgreementExpiresAtRangeRule(1000, 86400))));
    }
}
