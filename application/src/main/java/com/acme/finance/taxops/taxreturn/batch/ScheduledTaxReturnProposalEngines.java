package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTaxReturnProposalEngines {
    private ScheduledTaxReturnProposalEngines() {}

    public static ScheduledTaxReturnProposalEngine defaultScheduledTaxReturnProposalEngine() {
        return new ScheduledTaxReturnProposalEngine(
                new ArrayList<>(List.of(
                        new TitleScheduledTaxReturnProposalAdjuster(new HashMap<>(Map.of("online", 0.82))),
                        new MinimumScheduledTaxReturnProposalAdjuster(38.8),
                        new RoundingScheduledTaxReturnProposalAdjuster(1.0))),
                new ArrayList<>(),
                0.7,
                27107.8);
    }
}
