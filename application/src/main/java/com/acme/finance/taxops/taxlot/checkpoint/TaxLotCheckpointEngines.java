package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotCheckpointEngines {
    private TaxLotCheckpointEngines() {}

    public static TaxLotCheckpointEngine defaultTaxLotCheckpointEngine(Registry flags) {
        return new TaxLotCheckpointEngine(
                new ArrayList<>(List.of(
                        new TaxLotCheckpointTaxRateOffsetAdjuster(1.81),
                        new TitleTaxLotCheckpointAdjuster(new HashMap<>(Map.of("south", 1.32, "east", 0.77))),
                        new FlaggedTaxLotCheckpointAdjuster(flags, "tax-lot-checkpoint-manual", -5.5),
                        new RoundingTaxLotCheckpointAdjuster(5.0))),
                new ArrayList<>(),
                3.1,
                21302.5);
    }
}
