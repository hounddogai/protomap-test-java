package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendProposalStores {
    private VendorSpendProposalStores() {}

    public static VendorSpendProposalStore newMemoryVendorSpendProposalStore() {
        return new MemoryVendorSpendProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendProposalStore newCachedVendorSpendProposalStore(VendorSpendProposalStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendProposalStore(
                inner,
                Caches.<VendorSpendProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendProposal> findVendorSpendProposals(VendorSpendProposalStore store, VendorSpendProposalQuery query) {
        return query.apply(store.list());
    }
}
