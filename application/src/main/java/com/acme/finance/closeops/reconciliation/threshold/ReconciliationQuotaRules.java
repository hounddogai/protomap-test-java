package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationQuotaRules {
    private ReconciliationQuotaRules() {}

    public static ReconciliationQuotaValidator defaultReconciliationQuotaValidator() {
        return new ReconciliationQuotaValidator(
                new ArrayList<>(List.of(
                        new ReconciliationQuotaLedgerCodeLengthRule(255),
                        new ReconciliationQuotaExposureRangeRule(8.7, 2068.0),
                        new ReconciliationQuotaCapacityRangeRule(64, 3600),
                        new ReconciliationQuotaCodePrefixRule("REF"))));
    }
}
