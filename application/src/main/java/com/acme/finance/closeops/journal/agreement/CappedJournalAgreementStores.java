package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedJournalAgreementStores {
    private CappedJournalAgreementStores() {}

    public static CappedJournalAgreementStore newMemoryCappedJournalAgreementStore() {
        return new MemoryCappedJournalAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedJournalAgreementStore newCachedCappedJournalAgreementStore(CappedJournalAgreementStore inner, int ttl, Clock clock) {
        return new CachedCappedJournalAgreementStore(
                inner,
                Caches.<CappedJournalAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedJournalAgreement> findCappedJournalAgreements(CappedJournalAgreementStore store, CappedJournalAgreementQuery query) {
        return query.apply(store.list());
    }
}
