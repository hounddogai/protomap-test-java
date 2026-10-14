package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseProposalWorkflows {
    private RightOfUseProposalWorkflows() {}

    public static RightOfUseProposalCoordinator newRightOfUseProposalCoordinator(RightOfUseProposalStore store, Clock clock) {
        return new RightOfUseProposalCoordinator(
                store,
                RightOfUseProposalRules.defaultRightOfUseProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
