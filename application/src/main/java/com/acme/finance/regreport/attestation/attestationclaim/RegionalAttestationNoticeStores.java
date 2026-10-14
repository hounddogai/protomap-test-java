package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAttestationNoticeStores {
    private RegionalAttestationNoticeStores() {}

    public static RegionalAttestationNoticeStore newMemoryRegionalAttestationNoticeStore() {
        return new MemoryRegionalAttestationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAttestationNoticeStore newCachedRegionalAttestationNoticeStore(RegionalAttestationNoticeStore inner, int ttl, Clock clock) {
        return new CachedRegionalAttestationNoticeStore(
                inner,
                Caches.<RegionalAttestationNotice>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAttestationNotice> findRegionalAttestationNotices(RegionalAttestationNoticeStore store, RegionalAttestationNoticeQuery query) {
        return query.apply(store.list());
    }
}
