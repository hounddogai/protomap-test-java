package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalPurchaseCardMilestoneStores {
    private RegionalPurchaseCardMilestoneStores() {}

    public static RegionalPurchaseCardMilestoneStore newMemoryRegionalPurchaseCardMilestoneStore() {
        return new MemoryRegionalPurchaseCardMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalPurchaseCardMilestoneStore newCachedRegionalPurchaseCardMilestoneStore(RegionalPurchaseCardMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRegionalPurchaseCardMilestoneStore(
                inner,
                Caches.<RegionalPurchaseCardMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalPurchaseCardMilestone> findRegionalPurchaseCardMilestones(RegionalPurchaseCardMilestoneStore store, RegionalPurchaseCardMilestoneQuery query) {
        return query.apply(store.list());
    }
}
