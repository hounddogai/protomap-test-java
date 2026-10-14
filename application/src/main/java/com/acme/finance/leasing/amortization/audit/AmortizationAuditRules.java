package com.acme.finance.leasing.amortization.audit;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationAuditRules {
    private AmortizationAuditRules() {}

    public static AmortizationAuditValidator defaultAmortizationAuditValidator() {
        return new AmortizationAuditValidator(
                new ArrayList<>(List.of(
                        new AmortizationAuditCodePrefixRule("ACM"),
                        new AmortizationAuditCostCenterLengthRule(255),
                        new AmortizationAuditRequiredCostCenterRule("amortization audit needs a value"),
                        new AmortizationAuditArchivedGuardRule(8.0))));
    }
}
