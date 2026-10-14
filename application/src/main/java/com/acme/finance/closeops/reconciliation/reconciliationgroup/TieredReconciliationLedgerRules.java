package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class TieredReconciliationLedgerRules {
    private TieredReconciliationLedgerRules() {}

    public static TieredReconciliationLedgerValidator defaultTieredReconciliationLedgerValidator() {
        return new TieredReconciliationLedgerValidator(
                new ArrayList<>(List.of(
                        new TieredReconciliationLedgerChannelLengthRule(16),
                        new TieredReconciliationLedgerCostCenterLengthRule(120),
                        new TieredReconciliationLedgerRequiredCostCenterRule("tiered reconciliation ledger needs this field"))));
    }
}
