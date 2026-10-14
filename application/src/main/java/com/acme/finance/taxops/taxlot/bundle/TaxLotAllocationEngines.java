package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotAllocationEngines {
    private TaxLotAllocationEngines() {}

    public static TaxLotAllocationEngine defaultTaxLotAllocationEngine(Registry flags) {
        return new TaxLotAllocationEngine(
                new ArrayList<>(List.of(
                        new FlaggedTaxLotAllocationAdjuster(flags, "tax-lot-allocation-pending", -3.4),
                        new RoundingTaxLotAllocationAdjuster(0.05),
                        new PercentTaxLotAllocationAdjuster(-15.4),
                        new MinimumTaxLotAllocationAdjuster(6.6))),
                new ArrayList<>(),
                2.8,
                69234.1);
    }
}
