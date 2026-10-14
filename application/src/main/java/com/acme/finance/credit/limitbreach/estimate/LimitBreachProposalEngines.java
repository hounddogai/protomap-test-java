package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachProposalEngines {
    private LimitBreachProposalEngines() {}

    public static LimitBreachProposalEngine defaultLimitBreachProposalEngine(Registry flags) {
        return new LimitBreachProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingLimitBreachProposalAdjuster(0.25),
                        new FlaggedLimitBreachProposalAdjuster(flags, "limit-breach-proposal-capped", -9.6),
                        new CapLimitBreachProposalAdjuster(48369.0))),
                new ArrayList<>(),
                0.5,
                96169.2);
    }
}
