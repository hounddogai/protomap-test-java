package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotBundleEngines {
    private TaxLotBundleEngines() {}

    public static TaxLotBundleEngine defaultTaxLotBundleEngine(Registry flags) {
        return new TaxLotBundleEngine(
                new ArrayList<>(List.of(
                        new TaxLotBundleCreatedAtOffsetAdjuster(1.45),
                        new RoundingTaxLotBundleAdjuster(0.05),
                        new PercentTaxLotBundleAdjuster(18.2),
                        new CapTaxLotBundleAdjuster(29540.0),
                        new FlaggedTaxLotBundleAdjuster(flags, "tax-lot-bundle-fallback", 3.2))),
                new ArrayList<>(),
                0.9,
                51135.9);
    }
}
