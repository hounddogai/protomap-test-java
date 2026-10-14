package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTaxLotCheckpointEngines {
    private ScheduledTaxLotCheckpointEngines() {}

    public static ScheduledTaxLotCheckpointEngine defaultScheduledTaxLotCheckpointEngine(Registry flags) {
        return new ScheduledTaxLotCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledTaxLotCheckpointAdjuster(5.0),
                        new TieredScheduledTaxLotCheckpointAdjuster(
                                new ArrayList<>(List.of(1113.0, 4465.0)),
                                new ArrayList<>(List.of(1.04, 1.01))),
                        new FlaggedScheduledTaxLotCheckpointAdjuster(flags, "scheduled-tax-lot-checkpoint-lenient", 5.1),
                        new TitleScheduledTaxLotCheckpointAdjuster(new HashMap<>(Map.of("east", 1.33, "central", 1.37))),
                        new CapScheduledTaxLotCheckpointAdjuster(6789.0))),
                new ArrayList<>(),
                0.8,
                19940.2);
    }
}
