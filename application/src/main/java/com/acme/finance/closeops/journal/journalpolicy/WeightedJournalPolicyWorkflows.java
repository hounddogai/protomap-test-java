package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedJournalPolicyWorkflows {
    private WeightedJournalPolicyWorkflows() {}

    public static WeightedJournalPolicyService newWeightedJournalPolicyService(WeightedJournalPolicyStore store, Clock clock) {
        return new WeightedJournalPolicyService(
                store,
                WeightedJournalPolicyRules.defaultWeightedJournalPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
