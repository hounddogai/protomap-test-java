package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalJournalPolicyWorkflows {
    private RegionalJournalPolicyWorkflows() {}

    public static RegionalJournalPolicyService newRegionalJournalPolicyService(RegionalJournalPolicyStore store, Clock clock) {
        return new RegionalJournalPolicyService(
                store,
                RegionalJournalPolicyRules.defaultRegionalJournalPolicyValidator(),
                clock,
                new ArrayList<>(),
                RegionalJournalPolicyEngines.defaultRegionalJournalPolicyEngine());
    }
}
