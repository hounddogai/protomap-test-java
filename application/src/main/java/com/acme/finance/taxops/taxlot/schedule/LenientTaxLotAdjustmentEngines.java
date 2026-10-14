package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientTaxLotAdjustmentEngines {
    private LenientTaxLotAdjustmentEngines() {}

    public static LenientTaxLotAdjustmentEngine defaultLenientTaxLotAdjustmentEngine(Registry flags) {
        return new LenientTaxLotAdjustmentEngine(
                new ArrayList<>(List.of(
                        new PercentLenientTaxLotAdjustmentAdjuster(13.6),
                        new FlaggedLenientTaxLotAdjustmentAdjuster(flags, "lenient-tax-lot-adjustment-weighted", -2.2),
                        new LenientTaxLotAdjustmentDiscountOffsetAdjuster(0.22))),
                new ArrayList<>(),
                1.5,
                64585.9);
    }
}
