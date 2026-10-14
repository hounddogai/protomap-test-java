package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingBaselineStores {
    private WithholdingBaselineStores() {}

    public static WithholdingBaselineStore newMemoryWithholdingBaselineStore() {
        return new MemoryWithholdingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingBaselineStore newCachedWithholdingBaselineStore(WithholdingBaselineStore inner, int ttl, Clock clock) {
        return new CachedWithholdingBaselineStore(
                inner,
                Caches.<WithholdingBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingBaseline> findWithholdingBaselines(WithholdingBaselineStore store, WithholdingBaselineQuery query) {
        return query.apply(store.list());
    }
}
