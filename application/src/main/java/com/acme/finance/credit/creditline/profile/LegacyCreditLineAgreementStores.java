package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCreditLineAgreementStores {
    private LegacyCreditLineAgreementStores() {}

    public static LegacyCreditLineAgreementStore newMemoryLegacyCreditLineAgreementStore() {
        return new MemoryLegacyCreditLineAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCreditLineAgreementStore newCachedLegacyCreditLineAgreementStore(LegacyCreditLineAgreementStore inner, int ttl, Clock clock) {
        return new CachedLegacyCreditLineAgreementStore(
                inner,
                Caches.<LegacyCreditLineAgreement>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCreditLineAgreement> findLegacyCreditLineAgreements(LegacyCreditLineAgreementStore store, LegacyCreditLineAgreementQuery query) {
        return query.apply(store.list());
    }
}
