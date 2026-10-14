package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingTaxLotCycleEngines {
    private PendingTaxLotCycleEngines() {}

    public static PendingTaxLotCycleEngine defaultPendingTaxLotCycleEngine(Registry flags) {
        return new PendingTaxLotCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingTaxLotCycleAdjuster(0.05),
                        new CapPendingTaxLotCycleAdjuster(39697.0),
                        new FlaggedPendingTaxLotCycleAdjuster(flags, "pending-tax-lot-cycle-fallback", -5.2))),
                new ArrayList<>(),
                1.1,
                12618.6);
    }
}
