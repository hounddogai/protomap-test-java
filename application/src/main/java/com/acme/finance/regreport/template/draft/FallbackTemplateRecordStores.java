package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackTemplateRecordStores {
    private FallbackTemplateRecordStores() {}

    public static FallbackTemplateRecordStore newMemoryFallbackTemplateRecordStore() {
        return new MemoryFallbackTemplateRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackTemplateRecordStore newCachedFallbackTemplateRecordStore(FallbackTemplateRecordStore inner, int ttl, Clock clock) {
        return new CachedFallbackTemplateRecordStore(
                inner,
                Caches.<FallbackTemplateRecord>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackTemplateRecord> findFallbackTemplateRecords(FallbackTemplateRecordStore store, FallbackTemplateRecordQuery query) {
        return query.apply(store.list());
    }
}
