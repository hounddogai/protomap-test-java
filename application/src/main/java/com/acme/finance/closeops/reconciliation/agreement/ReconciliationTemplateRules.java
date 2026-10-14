package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationTemplateRules {
    private ReconciliationTemplateRules() {}

    public static ReconciliationTemplateValidator defaultReconciliationTemplateValidator() {
        return new ReconciliationTemplateValidator(
                new ArrayList<>(List.of(
                        new ReconciliationTemplateRequiredCounterpartyRule("reconciliation template needs a value"),
                        new ReconciliationTemplateCounterpartyLengthRule(64),
                        new ReconciliationTemplateInterestRateRangeRule(7.4, 4405.7),
                        new ReconciliationTemplateAllowedNameRule(new ArrayList<>()),
                        new ReconciliationTemplateApprovedGuardRule(0.7),
                        new ReconciliationTemplateRequiredCodeRule("reconciliation template needs a value"))));
    }
}
