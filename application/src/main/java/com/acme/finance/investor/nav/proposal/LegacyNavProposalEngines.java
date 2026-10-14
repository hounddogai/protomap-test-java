package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public final class LegacyNavProposalEngines {
    private LegacyNavProposalEngines() {}

    public static LegacyNavProposalEngine defaultLegacyNavProposalEngine() {
        return new LegacyNavProposalEngine(
                new ArrayList<>(List.of(
                        new CapLegacyNavProposalAdjuster(15213.0),
                        new TieredLegacyNavProposalAdjuster(
                                new ArrayList<>(List.of(2380.0, 5508.0, 6073.0)),
                                new ArrayList<>(List.of(1.14, 1.06, 0.83))),
                        new LegacyNavProposalRateOffsetAdjuster(1.78),
                        new RoundingLegacyNavProposalAdjuster(0.5))),
                new ArrayList<>(),
                3.3,
                82636.0);
    }
}
