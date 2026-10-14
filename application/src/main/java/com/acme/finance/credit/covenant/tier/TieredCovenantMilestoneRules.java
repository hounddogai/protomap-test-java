package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public final class TieredCovenantMilestoneRules {
    private TieredCovenantMilestoneRules() {}

    public static TieredCovenantMilestoneValidator defaultTieredCovenantMilestoneValidator() {
        return new TieredCovenantMilestoneValidator(
                new ArrayList<>(List.of(
                        new TieredCovenantMilestoneRequiredNameRule("tiered covenant milestone needs a value"),
                        new TieredCovenantMilestoneLedgerCodeLengthRule(32),
                        new TieredCovenantMilestoneCodeLengthRule(3600))));
    }
}
