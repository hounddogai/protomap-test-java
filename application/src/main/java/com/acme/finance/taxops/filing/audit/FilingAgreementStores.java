package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingAgreementStores {
    private FilingAgreementStores() {}

    public static FilingAgreementStore newMemoryFilingAgreementStore() {
        return new MemoryFilingAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingAgreementStore newCachedFilingAgreementStore(FilingAgreementStore inner, int ttl, Clock clock) {
        return new CachedFilingAgreementStore(inner, Caches.<FilingAgreement>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingAgreement> findFilingAgreements(FilingAgreementStore store, FilingAgreementQuery query) {
        return query.apply(store.list());
    }
}
