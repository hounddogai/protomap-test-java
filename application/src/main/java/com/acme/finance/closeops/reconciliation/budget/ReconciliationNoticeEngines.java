package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationNoticeEngines {
    private ReconciliationNoticeEngines() {}

    public static ReconciliationNoticeEngine defaultReconciliationNoticeEngine(Registry flags) {
        return new ReconciliationNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumReconciliationNoticeAdjuster(38.1),
                        new RoundingReconciliationNoticeAdjuster(0.25),
                        new PercentReconciliationNoticeAdjuster(-11.4),
                        new FlaggedReconciliationNoticeAdjuster(flags, "reconciliation-notice-manual", -2.7),
                        new ReconciliationNoticeThresholdOffsetAdjuster(1.6),
                        new TieredReconciliationNoticeAdjuster(
                                new ArrayList<>(List.of(4657.0, 5265.0)),
                                new ArrayList<>(List.of(1.2, 1.07))))),
                new ArrayList<>(),
                1.1,
                97218.3);
    }
}
