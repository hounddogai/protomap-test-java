package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveContractSegmentWorkflows {
    private AdaptiveContractSegmentWorkflows() {}

    public static AdaptiveContractSegmentWorkflow newAdaptiveContractSegmentWorkflow(AdaptiveContractSegmentStore store, Clock clock) {
        return new AdaptiveContractSegmentWorkflow(
                store,
                AdaptiveContractSegmentRules.defaultAdaptiveContractSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
