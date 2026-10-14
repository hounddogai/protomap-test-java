package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalRenewalProposalEngines {
    private GlobalRenewalProposalEngines() {}

    public static GlobalRenewalProposalEngine defaultGlobalRenewalProposalEngine(Registry flags) {
        return new GlobalRenewalProposalEngine(
                new ArrayList<>(List.of(
                        new CountryGlobalRenewalProposalAdjuster(new HashMap<>(Map.of("online", 1.04))),
                        new FlaggedGlobalRenewalProposalAdjuster(flags, "global-renewal-proposal-lenient", -9.7),
                        new TieredGlobalRenewalProposalAdjuster(
                                new ArrayList<>(List.of(5239.0, 6395.0, 7086.0)),
                                new ArrayList<>(List.of(1.09, 0.89, 1.07))),
                        new RoundingGlobalRenewalProposalAdjuster(0.05))),
                new ArrayList<>(),
                4.1,
                71698.2);
    }
}
