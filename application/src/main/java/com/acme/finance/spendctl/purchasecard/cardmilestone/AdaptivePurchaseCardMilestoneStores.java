package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptivePurchaseCardMilestoneStores {
    private AdaptivePurchaseCardMilestoneStores() {}

    public static AdaptivePurchaseCardMilestoneStore newMemoryAdaptivePurchaseCardMilestoneStore() {
        return new MemoryAdaptivePurchaseCardMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptivePurchaseCardMilestoneStore newCachedAdaptivePurchaseCardMilestoneStore(AdaptivePurchaseCardMilestoneStore inner, int ttl, Clock clock) {
        return new CachedAdaptivePurchaseCardMilestoneStore(
                inner,
                Caches.<AdaptivePurchaseCardMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptivePurchaseCardMilestone> findAdaptivePurchaseCardMilestones(AdaptivePurchaseCardMilestoneStore store, AdaptivePurchaseCardMilestoneQuery query) {
        return query.apply(store.list());
    }
}
