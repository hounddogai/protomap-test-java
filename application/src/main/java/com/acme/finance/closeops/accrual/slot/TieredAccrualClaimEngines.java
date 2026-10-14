package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredAccrualClaimEngines {
    private TieredAccrualClaimEngines() {}

    public static TieredAccrualClaimEngine defaultTieredAccrualClaimEngine(Registry flags) {
        return new TieredAccrualClaimEngine(
                new ArrayList<>(List.of(
                        new CapTieredAccrualClaimAdjuster(11731.0),
                        new MinimumTieredAccrualClaimAdjuster(30.8),
                        new TieredAccrualClaimWindowDaysOffsetAdjuster(0.29),
                        new FlaggedTieredAccrualClaimAdjuster(flags, "tiered-accrual-claim-fallback", -3.8),
                        new PercentTieredAccrualClaimAdjuster(14.8),
                        new RoundingTieredAccrualClaimAdjuster(0.25))),
                new ArrayList<>(),
                4.5,
                81129.4);
    }
}
