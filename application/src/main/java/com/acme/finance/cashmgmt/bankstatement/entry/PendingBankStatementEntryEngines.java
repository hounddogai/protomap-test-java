package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public final class PendingBankStatementEntryEngines {
    private PendingBankStatementEntryEngines() {}

    public static PendingBankStatementEntryEngine defaultPendingBankStatementEntryEngine() {
        return new PendingBankStatementEntryEngine(
                new ArrayList<>(List.of(
                        new CapPendingBankStatementEntryAdjuster(29512.0),
                        new PendingBankStatementEntryPrincipalOffsetAdjuster(0.7),
                        new RoundingPendingBankStatementEntryAdjuster(0.05))),
                new ArrayList<>(),
                2.1,
                37863.7);
    }
}
