package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingJournalAgreementStores {
    private RollingJournalAgreementStores() {}

    public static RollingJournalAgreementStore newMemoryRollingJournalAgreementStore() {
        return new MemoryRollingJournalAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingJournalAgreementStore newCachedRollingJournalAgreementStore(RollingJournalAgreementStore inner, int ttl, Clock clock) {
        return new CachedRollingJournalAgreementStore(
                inner,
                Caches.<RollingJournalAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingJournalAgreement> findRollingJournalAgreements(RollingJournalAgreementStore store, RollingJournalAgreementQuery query) {
        return query.apply(store.list());
    }
}
