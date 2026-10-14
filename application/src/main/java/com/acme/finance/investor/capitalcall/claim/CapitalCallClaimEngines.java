package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallClaimEngines {
    private CapitalCallClaimEngines() {}

    public static CapitalCallClaimEngine defaultCapitalCallClaimEngine() {
        return new CapitalCallClaimEngine(
                new ArrayList<>(List.of(
                        new PercentCapitalCallClaimAdjuster(18.8),
                        new CategoryCapitalCallClaimAdjuster(new HashMap<>(Map.of("east", 0.75, "west", 0.72))),
                        new CapitalCallClaimDiscountOffsetAdjuster(1.29))),
                new ArrayList<>(),
                1.2,
                51936.5);
    }
}
