package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingDigestWorkflows {
    private WithholdingDigestWorkflows() {}

    public static WithholdingDigestManager newWithholdingDigestManager(WithholdingDigestStore store, Clock clock) {
        return new WithholdingDigestManager(
                store,
                WithholdingDigestRules.defaultWithholdingDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
