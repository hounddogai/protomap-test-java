package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientValidationAdjustmentStores {
    private LenientValidationAdjustmentStores() {}

    public static LenientValidationAdjustmentStore newMemoryLenientValidationAdjustmentStore() {
        return new MemoryLenientValidationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientValidationAdjustmentStore newCachedLenientValidationAdjustmentStore(LenientValidationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedLenientValidationAdjustmentStore(
                inner,
                Caches.<LenientValidationAdjustment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientValidationAdjustment> findLenientValidationAdjustments(LenientValidationAdjustmentStore store, LenientValidationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
