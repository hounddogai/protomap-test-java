package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalReconciliationOverrideEngines {
    private SeasonalReconciliationOverrideEngines() {}

    public static SeasonalReconciliationOverrideEngine defaultSeasonalReconciliationOverrideEngine(Registry flags) {
        return new SeasonalReconciliationOverrideEngine(
                new ArrayList<>(List.of(
                        new SeasonalReconciliationOverrideStartsAtOffsetAdjuster(1.45),
                        new LabelSeasonalReconciliationOverrideAdjuster(new HashMap<>(Map.of("central", 0.96))),
                        new RoundingSeasonalReconciliationOverrideAdjuster(0.5),
                        new FlaggedSeasonalReconciliationOverrideAdjuster(
                                flags,
                                "seasonal-reconciliation-override-lenient",
                                -3.1))),
                new ArrayList<>(),
                0.3,
                63220.2);
    }
}
