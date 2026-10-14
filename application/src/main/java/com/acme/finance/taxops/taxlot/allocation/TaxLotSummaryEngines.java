package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotSummaryEngines {
    private TaxLotSummaryEngines() {}

    public static TaxLotSummaryEngine defaultTaxLotSummaryEngine(Registry flags) {
        return new TaxLotSummaryEngine(
                new ArrayList<>(List.of(
                        new TaxLotSummaryBudgetOffsetAdjuster(1.16),
                        new PercentTaxLotSummaryAdjuster(18.8),
                        new RoundingTaxLotSummaryAdjuster(0.1),
                        new FlaggedTaxLotSummaryAdjuster(flags, "tax-lot-summary-fallback", -4.3),
                        new MinimumTaxLotSummaryAdjuster(25.2))),
                new ArrayList<>(),
                2.7,
                87082.9);
    }
}
