package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineTierStores {
    private CreditLineTierStores() {}

    public static CreditLineTierStore newMemoryCreditLineTierStore() {
        return new MemoryCreditLineTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineTierStore newCachedCreditLineTierStore(CreditLineTierStore inner, int ttl, Clock clock) {
        return new CachedCreditLineTierStore(inner, Caches.<CreditLineTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineTier> findCreditLineTiers(CreditLineTierStore store, CreditLineTierQuery query) {
        return query.apply(store.list());
    }
}
