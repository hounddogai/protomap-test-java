package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverProposalStores {
    private DriverProposalStores() {}

    public static DriverProposalStore newMemoryDriverProposalStore() {
        return new MemoryDriverProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverProposalStore newCachedDriverProposalStore(DriverProposalStore inner, int ttl, Clock clock) {
        return new CachedDriverProposalStore(inner, Caches.<DriverProposal>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DriverProposal> findDriverProposals(DriverProposalStore store, DriverProposalQuery query) {
        return query.apply(store.list());
    }
}
