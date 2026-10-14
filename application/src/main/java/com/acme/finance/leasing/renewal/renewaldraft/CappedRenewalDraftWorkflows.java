package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedRenewalDraftWorkflows {
    private CappedRenewalDraftWorkflows() {}

    public static CappedRenewalDraftService newCappedRenewalDraftService(CappedRenewalDraftStore store, Clock clock, Registry flags) {
        return new CappedRenewalDraftService(
                store,
                CappedRenewalDraftRules.defaultCappedRenewalDraftValidator(),
                clock,
                new ArrayList<>(),
                CappedRenewalDraftEngines.defaultCappedRenewalDraftEngine(flags));
    }
}
