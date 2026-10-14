package com.acme.finance.regreport.validation.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationGroupStores {
    private ValidationGroupStores() {}

    public static ValidationGroupStore newMemoryValidationGroupStore() {
        return new MemoryValidationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationGroupStore newCachedValidationGroupStore(ValidationGroupStore inner, int ttl, Clock clock) {
        return new CachedValidationGroupStore(inner, Caches.<ValidationGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ValidationGroup> findValidationGroups(ValidationGroupStore store, ValidationGroupQuery query) {
        return query.apply(store.list());
    }
}
