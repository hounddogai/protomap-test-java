package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackRightOfUseSegmentWorkflows {
    private FallbackRightOfUseSegmentWorkflows() {}

    public static FallbackRightOfUseSegmentService newFallbackRightOfUseSegmentService(FallbackRightOfUseSegmentStore store, Clock clock) {
        return new FallbackRightOfUseSegmentService(
                store,
                FallbackRightOfUseSegmentRules.defaultFallbackRightOfUseSegmentValidator(),
                clock,
                new ArrayList<>(),
                FallbackRightOfUseSegmentEngines.defaultFallbackRightOfUseSegmentEngine());
    }
}
