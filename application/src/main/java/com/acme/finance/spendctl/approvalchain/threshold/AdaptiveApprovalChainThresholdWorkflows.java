package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveApprovalChainThresholdWorkflows {
    private AdaptiveApprovalChainThresholdWorkflows() {}

    public static AdaptiveApprovalChainThresholdCoordinator newAdaptiveApprovalChainThresholdCoordinator(AdaptiveApprovalChainThresholdStore store, Clock clock) {
        return new AdaptiveApprovalChainThresholdCoordinator(
                store,
                AdaptiveApprovalChainThresholdRules.defaultAdaptiveApprovalChainThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
