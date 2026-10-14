package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnNoticeEngines {
    private TaxReturnNoticeEngines() {}

    public static TaxReturnNoticeEngine defaultTaxReturnNoticeEngine(Registry flags) {
        return new TaxReturnNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxReturnNoticeAdjuster(0.5),
                        new CategoryTaxReturnNoticeAdjuster(
                                new HashMap<>(Map.of("north", 0.8, "central", 1.38, "retail", 0.77))),
                        new PercentTaxReturnNoticeAdjuster(22.1),
                        new CapTaxReturnNoticeAdjuster(5476.0),
                        new TieredTaxReturnNoticeAdjuster(
                                new ArrayList<>(List.of(2246.0, 4103.0, 5228.0)),
                                new ArrayList<>(List.of(0.8, 0.84, 1.13))),
                        new FlaggedTaxReturnNoticeAdjuster(flags, "tax-return-notice-weighted", -0.7))),
                new ArrayList<>(),
                4.4,
                85298.7);
    }
}
