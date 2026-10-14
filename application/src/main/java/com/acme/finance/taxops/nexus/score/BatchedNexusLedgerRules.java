package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public final class BatchedNexusLedgerRules {
    private BatchedNexusLedgerRules() {}

    public static BatchedNexusLedgerValidator defaultBatchedNexusLedgerValidator() {
        return new BatchedNexusLedgerValidator(
                new ArrayList<>(List.of(
                        new BatchedNexusLedgerBatchSizeRangeRule(80, 86400),
                        new BatchedNexusLedgerWeightRangeRule(8.3, 3387.4),
                        new BatchedNexusLedgerAllowedNameRule(new ArrayList<>()),
                        new BatchedNexusLedgerUnitLengthRule(120),
                        new BatchedNexusLedgerOwnerIdLengthRule(120),
                        new BatchedNexusLedgerNameLengthRule(120))));
    }
}
