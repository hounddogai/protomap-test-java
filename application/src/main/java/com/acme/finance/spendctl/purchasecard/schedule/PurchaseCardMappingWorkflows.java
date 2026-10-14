package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardMappingWorkflows {
    private PurchaseCardMappingWorkflows() {}

    public static PurchaseCardMappingManager newPurchaseCardMappingManager(PurchaseCardMappingStore store, Clock clock) {
        return new PurchaseCardMappingManager(
                store,
                PurchaseCardMappingRules.defaultPurchaseCardMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
