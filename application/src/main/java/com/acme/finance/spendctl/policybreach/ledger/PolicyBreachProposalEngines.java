package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachProposalEngines {
    private PolicyBreachProposalEngines() {}

    public static PolicyBreachProposalEngine defaultPolicyBreachProposalEngine(Registry flags) {
        return new PolicyBreachProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingPolicyBreachProposalAdjuster(0.1),
                        new CapPolicyBreachProposalAdjuster(16602.0),
                        new PolicyBreachProposalVersionOffsetAdjuster(1.55),
                        new FlaggedPolicyBreachProposalAdjuster(flags, "policy-breach-proposal-tiered", 2.2))),
                new ArrayList<>(),
                1.5,
                76972.4);
    }
}
