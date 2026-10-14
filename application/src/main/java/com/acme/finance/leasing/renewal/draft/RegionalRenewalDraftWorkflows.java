package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalRenewalDraftWorkflows {
    private RegionalRenewalDraftWorkflows() {}

    public static RegionalRenewalDraftDesk newRegionalRenewalDraftDesk(RegionalRenewalDraftStore store, Clock clock) {
        return new RegionalRenewalDraftDesk(
                store,
                RegionalRenewalDraftRules.defaultRegionalRenewalDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
