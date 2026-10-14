package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveTaxLotDraftEngines {
    private AdaptiveTaxLotDraftEngines() {}

    public static AdaptiveTaxLotDraftEngine defaultAdaptiveTaxLotDraftEngine(Registry flags) {
        return new AdaptiveTaxLotDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveTaxLotDraftAdjuster(0.1),
                        new PercentAdaptiveTaxLotDraftAdjuster(-24.9),
                        new FlaggedAdaptiveTaxLotDraftAdjuster(flags, "adaptive-tax-lot-draft-capped", -5.6),
                        new MinimumAdaptiveTaxLotDraftAdjuster(26.6),
                        new RegionAdaptiveTaxLotDraftAdjuster(new HashMap<>(Map.of("central", 1.33, "west", 1.17))),
                        new TieredAdaptiveTaxLotDraftAdjuster(
                                new ArrayList<>(List.of(1734.0, 3826.0, 6034.0, 7607.0)),
                                new ArrayList<>(List.of(0.92, 0.96, 1.04, 1.15))))),
                new ArrayList<>(),
                2.4,
                69115.9);
    }
}
