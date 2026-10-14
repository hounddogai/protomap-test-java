package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public final class TieredStatutoryReturnSnapshotRules {
    private TieredStatutoryReturnSnapshotRules() {}

    public static TieredStatutoryReturnSnapshotValidator defaultTieredStatutoryReturnSnapshotValidator() {
        return new TieredStatutoryReturnSnapshotValidator(
                new ArrayList<>(List.of(
                        new TieredStatutoryReturnSnapshotRevisionRangeRule(120, 3600),
                        new TieredStatutoryReturnSnapshotRequiredCodeRule("tiered statutory return snapshot needs this field"),
                        new TieredStatutoryReturnSnapshotSequenceRangeRule(16, 86400),
                        new TieredStatutoryReturnSnapshotAllowedNotesRule(new ArrayList<>(List.of("default"))),
                        new TieredStatutoryReturnSnapshotCodeLengthRule(3600))));
    }
}
