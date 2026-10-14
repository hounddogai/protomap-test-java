package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public final class ManualAllocationLedgerRules {
    private ManualAllocationLedgerRules() {}

    public static ManualAllocationLedgerValidator defaultManualAllocationLedgerValidator() {
        return new ManualAllocationLedgerValidator(
                new ArrayList<>(List.of(
                        new ManualAllocationLedgerRegionLengthRule(255),
                        new ManualAllocationLedgerRequiredLabelRule("manual allocation ledger needs this field"),
                        new ManualAllocationLedgerCodeLengthRule(80))));
    }
}
