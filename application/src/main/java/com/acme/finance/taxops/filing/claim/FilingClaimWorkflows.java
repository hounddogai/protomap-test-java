package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingClaimWorkflows {
    private FilingClaimWorkflows() {}

    public static FilingClaimService newFilingClaimService(FilingClaimStore store, Clock clock) {
        return new FilingClaimService(
                store,
                FilingClaimRules.defaultFilingClaimValidator(),
                clock,
                new ArrayList<>(),
                FilingClaimEngines.defaultFilingClaimEngine());
    }
}
