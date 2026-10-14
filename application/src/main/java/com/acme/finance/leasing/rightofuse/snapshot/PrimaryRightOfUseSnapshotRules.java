package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRightOfUseSnapshotRules {
    private PrimaryRightOfUseSnapshotRules() {}

    public static PrimaryRightOfUseSnapshotValidator defaultPrimaryRightOfUseSnapshotValidator() {
        return new PrimaryRightOfUseSnapshotValidator(
                new ArrayList<>(List.of(
                        new PrimaryRightOfUseSnapshotFiscalPeriodLengthRule(3600),
                        new PrimaryRightOfUseSnapshotRequiredNotesRule("primary right of use snapshot needs this field"),
                        new PrimaryRightOfUseSnapshotAllowedCodeRule(new ArrayList<>(List.of("weighted"))),
                        new PrimaryRightOfUseSnapshotNotesLengthRule(64),
                        new PrimaryRightOfUseSnapshotApprovedGuardRule(7.3),
                        new PrimaryRightOfUseSnapshotRequiredNameRule("primary right of use snapshot needs an entry"))));
    }
}
