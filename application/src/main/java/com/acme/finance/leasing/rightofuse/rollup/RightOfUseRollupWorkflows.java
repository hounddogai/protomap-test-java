package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RightOfUseRollupWorkflows {
    private RightOfUseRollupWorkflows() {}

    public static RightOfUseRollupDesk newRightOfUseRollupDesk(RightOfUseRollupStore store, Clock clock, Registry flags) {
        return new RightOfUseRollupDesk(
                store,
                RightOfUseRollupRules.defaultRightOfUseRollupValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseRollupEngines.defaultRightOfUseRollupEngine(flags));
    }
}
