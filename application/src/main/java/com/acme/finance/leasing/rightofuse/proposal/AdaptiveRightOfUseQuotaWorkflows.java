package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveRightOfUseQuotaWorkflows {
    private AdaptiveRightOfUseQuotaWorkflows() {}

    public static AdaptiveRightOfUseQuotaDesk newAdaptiveRightOfUseQuotaDesk(AdaptiveRightOfUseQuotaStore store, Clock clock) {
        return new AdaptiveRightOfUseQuotaDesk(
                store,
                AdaptiveRightOfUseQuotaRules.defaultAdaptiveRightOfUseQuotaValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveRightOfUseQuotaEngines.defaultAdaptiveRightOfUseQuotaEngine());
    }
}
