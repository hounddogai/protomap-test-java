package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CreditLineOverrideWorkflows {
    private CreditLineOverrideWorkflows() {}

    public static CreditLineOverrideManager newCreditLineOverrideManager(CreditLineOverrideStore store, Clock clock, Registry flags) {
        return new CreditLineOverrideManager(
                store,
                CreditLineOverrideRules.defaultCreditLineOverrideValidator(),
                clock,
                new ArrayList<>(),
                CreditLineOverrideEngines.defaultCreditLineOverrideEngine(flags));
    }
}
