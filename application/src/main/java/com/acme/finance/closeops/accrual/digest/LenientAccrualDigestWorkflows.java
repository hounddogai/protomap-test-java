package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientAccrualDigestWorkflows {
    private LenientAccrualDigestWorkflows() {}

    public static LenientAccrualDigestManager newLenientAccrualDigestManager(LenientAccrualDigestStore store, Clock clock, Registry flags) {
        return new LenientAccrualDigestManager(
                store,
                LenientAccrualDigestRules.defaultLenientAccrualDigestValidator(),
                clock,
                new ArrayList<>(),
                LenientAccrualDigestEngines.defaultLenientAccrualDigestEngine(flags));
    }
}
