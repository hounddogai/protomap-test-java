package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationNoticeStores {
    private AttestationNoticeStores() {}

    public static AttestationNoticeStore newMemoryAttestationNoticeStore() {
        return new MemoryAttestationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationNoticeStore newCachedAttestationNoticeStore(AttestationNoticeStore inner, int ttl, Clock clock) {
        return new CachedAttestationNoticeStore(inner, Caches.<AttestationNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AttestationNotice> findAttestationNotices(AttestationNoticeStore store, AttestationNoticeQuery query) {
        return query.apply(store.list());
    }
}
