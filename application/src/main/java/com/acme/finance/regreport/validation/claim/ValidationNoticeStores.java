package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationNoticeStores {
    private ValidationNoticeStores() {}

    public static ValidationNoticeStore newMemoryValidationNoticeStore() {
        return new MemoryValidationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationNoticeStore newCachedValidationNoticeStore(ValidationNoticeStore inner, int ttl, Clock clock) {
        return new CachedValidationNoticeStore(inner, Caches.<ValidationNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ValidationNotice> findValidationNotices(ValidationNoticeStore store, ValidationNoticeQuery query) {
        return query.apply(store.list());
    }
}
