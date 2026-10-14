package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationQuotaStores {
    private ValidationQuotaStores() {}

    public static ValidationQuotaStore newMemoryValidationQuotaStore() {
        return new MemoryValidationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationQuotaStore newCachedValidationQuotaStore(ValidationQuotaStore inner, int ttl, Clock clock) {
        return new CachedValidationQuotaStore(inner, Caches.<ValidationQuota>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ValidationQuota> findValidationQuotas(ValidationQuotaStore store, ValidationQuotaQuery query) {
        return query.apply(store.list());
    }
}
