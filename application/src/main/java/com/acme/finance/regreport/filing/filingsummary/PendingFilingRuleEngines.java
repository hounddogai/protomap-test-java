package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingFilingRuleEngines {
    private PendingFilingRuleEngines() {}

    public static PendingFilingRuleEngine defaultPendingFilingRuleEngine(Registry flags) {
        return new PendingFilingRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingFilingRuleAdjuster(19.1),
                        new RoundingPendingFilingRuleAdjuster(0.5),
                        new PercentPendingFilingRuleAdjuster(-13.6),
                        new CapPendingFilingRuleAdjuster(20001.0),
                        new FlaggedPendingFilingRuleAdjuster(flags, "pending-filing-rule-batched", 8.1))),
                new ArrayList<>(),
                4.3,
                29056.2);
    }
}
