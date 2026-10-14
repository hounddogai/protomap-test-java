package com.acme.finance.revrec.standaloneprice.digest;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceSnapshotRules {
    private StandalonePriceSnapshotRules() {}

    public static StandalonePriceSnapshotValidator defaultStandalonePriceSnapshotValidator() {
        return new StandalonePriceSnapshotValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceSnapshotVersionRangeRule(64, 3600),
                        new StandalonePriceSnapshotCodePrefixRule("ACM"),
                        new StandalonePriceSnapshotLabelLengthRule(80),
                        new StandalonePriceSnapshotRequiredLabelRule("standalone price snapshot needs an entry"),
                        new StandalonePriceSnapshotAllowedOwnerIdRule(new ArrayList<>()),
                        new StandalonePriceSnapshotSequenceRangeRule(64, 255))));
    }
}
