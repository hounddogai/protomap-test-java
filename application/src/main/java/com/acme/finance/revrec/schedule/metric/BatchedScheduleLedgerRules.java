package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public final class BatchedScheduleLedgerRules {
    private BatchedScheduleLedgerRules() {}

    public static BatchedScheduleLedgerValidator defaultBatchedScheduleLedgerValidator() {
        return new BatchedScheduleLedgerValidator(
                new ArrayList<>(List.of(
                        new BatchedScheduleLedgerAllowedCodeRule(new ArrayList<>(List.of("default"))),
                        new BatchedScheduleLedgerRequiredLabelRule("batched schedule ledger needs an entry"),
                        new BatchedScheduleLedgerRequiredCountryRule("batched schedule ledger needs an entry"))));
    }
}
