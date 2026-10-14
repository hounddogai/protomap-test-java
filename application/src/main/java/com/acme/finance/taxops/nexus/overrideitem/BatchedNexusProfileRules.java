package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class BatchedNexusProfileRules {
    private BatchedNexusProfileRules() {}

    public static BatchedNexusProfileValidator defaultBatchedNexusProfileValidator() {
        return new BatchedNexusProfileValidator(
                new ArrayList<>(List.of(
                        new BatchedNexusProfileCodeLengthRule(120),
                        new BatchedNexusProfileArchivedGuardRule(5.8),
                        new BatchedNexusProfileAllowedTitleRule(new ArrayList<>(List.of("global", "weighted", "lenient"))))));
    }
}
