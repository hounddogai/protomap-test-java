package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WithholdingRollupWorkflows {
    private WithholdingRollupWorkflows() {}

    public static WithholdingRollupDesk newWithholdingRollupDesk(WithholdingRollupStore store, Clock clock, Registry flags) {
        return new WithholdingRollupDesk(
                store,
                WithholdingRollupRules.defaultWithholdingRollupValidator(),
                clock,
                new ArrayList<>(),
                WithholdingRollupEngines.defaultWithholdingRollupEngine(flags));
    }
}
