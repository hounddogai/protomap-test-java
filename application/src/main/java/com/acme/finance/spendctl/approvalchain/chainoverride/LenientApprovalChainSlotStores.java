package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientApprovalChainSlotStores {
    private LenientApprovalChainSlotStores() {}

    public static LenientApprovalChainSlotStore newMemoryLenientApprovalChainSlotStore() {
        return new MemoryLenientApprovalChainSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientApprovalChainSlotStore newCachedLenientApprovalChainSlotStore(LenientApprovalChainSlotStore inner, int ttl, Clock clock) {
        return new CachedLenientApprovalChainSlotStore(
                inner,
                Caches.<LenientApprovalChainSlot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientApprovalChainSlot> findLenientApprovalChainSlots(LenientApprovalChainSlotStore store, LenientApprovalChainSlotQuery query) {
        return query.apply(store.list());
    }
}
