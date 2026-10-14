package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalAccrualClaimEngines {
    private RegionalAccrualClaimEngines() {}

    public static RegionalAccrualClaimEngine defaultRegionalAccrualClaimEngine(Registry flags) {
        return new RegionalAccrualClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalAccrualClaimAdjuster(0.25),
                        new FlaggedRegionalAccrualClaimAdjuster(flags, "regional-accrual-claim-global", -8.0),
                        new PercentRegionalAccrualClaimAdjuster(-20.9))),
                new ArrayList<>(),
                1.8,
                95862.2);
    }
}
