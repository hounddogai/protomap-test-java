package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAttestationNoticeStores {
    private CappedAttestationNoticeStores() {}

    public static CappedAttestationNoticeStore newMemoryCappedAttestationNoticeStore() {
        return new MemoryCappedAttestationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAttestationNoticeStore newCachedCappedAttestationNoticeStore(CappedAttestationNoticeStore inner, int ttl, Clock clock) {
        return new CachedCappedAttestationNoticeStore(
                inner,
                Caches.<CappedAttestationNotice>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedAttestationNotice> findCappedAttestationNotices(CappedAttestationNoticeStore store, CappedAttestationNoticeQuery query) {
        return query.apply(store.list());
    }
}
