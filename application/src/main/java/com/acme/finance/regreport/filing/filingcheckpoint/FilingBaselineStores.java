package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingBaselineStores {
    private FilingBaselineStores() {}

    public static FilingBaselineStore newMemoryFilingBaselineStore() {
        return new MemoryFilingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingBaselineStore newCachedFilingBaselineStore(FilingBaselineStore inner, int ttl, Clock clock) {
        return new CachedFilingBaselineStore(inner, Caches.<FilingBaseline>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingBaseline> findFilingBaselines(FilingBaselineStore store, FilingBaselineQuery query) {
        return query.apply(store.list());
    }
}
