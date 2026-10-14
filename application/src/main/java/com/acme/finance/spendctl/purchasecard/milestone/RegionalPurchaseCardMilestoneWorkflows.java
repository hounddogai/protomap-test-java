package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalPurchaseCardMilestoneWorkflows {
    private RegionalPurchaseCardMilestoneWorkflows() {}

    public static RegionalPurchaseCardMilestoneCoordinator newRegionalPurchaseCardMilestoneCoordinator(RegionalPurchaseCardMilestoneStore store, Clock clock) {
        return new RegionalPurchaseCardMilestoneCoordinator(
                store,
                RegionalPurchaseCardMilestoneRules.defaultRegionalPurchaseCardMilestoneValidator(),
                clock,
                new ArrayList<>(),
                RegionalPurchaseCardMilestoneEngines.defaultRegionalPurchaseCardMilestoneEngine());
    }
}
