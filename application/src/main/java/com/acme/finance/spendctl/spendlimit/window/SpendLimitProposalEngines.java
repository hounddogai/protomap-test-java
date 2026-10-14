package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitProposalEngines {
    private SpendLimitProposalEngines() {}

    public static SpendLimitProposalEngine defaultSpendLimitProposalEngine() {
        return new SpendLimitProposalEngine(
                new ArrayList<>(List.of(
                        new MinimumSpendLimitProposalAdjuster(27.5),
                        new CategorySpendLimitProposalAdjuster(new HashMap<>(Map.of("central", 1.22, "online", 1.05))),
                        new CapSpendLimitProposalAdjuster(30803.0))),
                new ArrayList<>(),
                2.5,
                29209.6);
    }
}
