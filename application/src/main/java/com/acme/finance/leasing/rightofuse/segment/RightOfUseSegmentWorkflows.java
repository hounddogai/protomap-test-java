package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseSegmentWorkflows {
    private RightOfUseSegmentWorkflows() {}

    public static RightOfUseSegmentService newRightOfUseSegmentService(RightOfUseSegmentStore store, Clock clock) {
        return new RightOfUseSegmentService(
                store,
                RightOfUseSegmentRules.defaultRightOfUseSegmentValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseSegmentEngines.defaultRightOfUseSegmentEngine());
    }
}
