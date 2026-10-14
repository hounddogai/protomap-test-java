package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseCheckpointWorkflows {
    private RightOfUseCheckpointWorkflows() {}

    public static RightOfUseCheckpointDesk newRightOfUseCheckpointDesk(RightOfUseCheckpointStore store, Clock clock) {
        return new RightOfUseCheckpointDesk(
                store,
                RightOfUseCheckpointRules.defaultRightOfUseCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
