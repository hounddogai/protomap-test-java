package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalFundSlotEngines {
    private GlobalFundSlotEngines() {}

    public static GlobalFundSlotEngine defaultGlobalFundSlotEngine(Registry flags) {
        return new GlobalFundSlotEngine(
                new ArrayList<>(List.of(
                        new CapGlobalFundSlotAdjuster(1631.0),
                        new FlaggedGlobalFundSlotAdjuster(flags, "global-fund-slot-weighted", 5.0),
                        new PercentGlobalFundSlotAdjuster(-21.3))),
                new ArrayList<>(),
                3.8,
                83630.8);
    }
}
