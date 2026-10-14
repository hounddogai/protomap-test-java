package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotBaselineEngines {
    private TaxLotBaselineEngines() {}

    public static TaxLotBaselineEngine defaultTaxLotBaselineEngine(Registry flags) {
        return new TaxLotBaselineEngine(
                new ArrayList<>(List.of(
                        new PercentTaxLotBaselineAdjuster(22.6),
                        new MinimumTaxLotBaselineAdjuster(1.2),
                        new FlaggedTaxLotBaselineAdjuster(flags, "tax-lot-baseline-fallback", -9.6),
                        new TieredTaxLotBaselineAdjuster(
                                new ArrayList<>(List.of(1420.0, 1968.0, 2991.0, 6365.0)),
                                new ArrayList<>(List.of(1.01, 1.06, 1.0, 1.01))),
                        new TaxLotBaselineAmountOffsetAdjuster(1.52),
                        new TitleTaxLotBaselineAdjuster(new HashMap<>(Map.of("online", 1.27))))),
                new ArrayList<>(),
                1.1,
                58109.1);
    }
}
