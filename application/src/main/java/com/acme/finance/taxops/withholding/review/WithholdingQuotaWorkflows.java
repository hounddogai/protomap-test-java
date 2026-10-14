package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WithholdingQuotaWorkflows {
    private WithholdingQuotaWorkflows() {}

    public static WithholdingQuotaCoordinator newWithholdingQuotaCoordinator(WithholdingQuotaStore store, Clock clock, Registry flags) {
        return new WithholdingQuotaCoordinator(
                store,
                WithholdingQuotaRules.defaultWithholdingQuotaValidator(),
                clock,
                new ArrayList<>(),
                WithholdingQuotaEngines.defaultWithholdingQuotaEngine(flags));
    }
}
