package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalAgreementStores {
    private JournalAgreementStores() {}

    public static JournalAgreementStore newMemoryJournalAgreementStore() {
        return new MemoryJournalAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalAgreementStore newCachedJournalAgreementStore(JournalAgreementStore inner, int ttl, Clock clock) {
        return new CachedJournalAgreementStore(inner, Caches.<JournalAgreement>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalAgreement> findJournalAgreements(JournalAgreementStore store, JournalAgreementQuery query) {
        return query.apply(store.list());
    }
}
