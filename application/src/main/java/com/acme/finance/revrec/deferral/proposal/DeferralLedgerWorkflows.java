package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralLedgerWorkflows {
    private DeferralLedgerWorkflows() {}

    public static DeferralLedgerManager newDeferralLedgerManager(DeferralLedgerStore store, Clock clock, Registry flags) {
        return new DeferralLedgerManager(
                store,
                DeferralLedgerRules.defaultDeferralLedgerValidator(),
                clock,
                new ArrayList<>(),
                DeferralLedgerEngines.defaultDeferralLedgerEngine(flags));
    }
}
