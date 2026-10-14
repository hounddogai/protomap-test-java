package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainForecastStores {
    private ApprovalChainForecastStores() {}

    public static ApprovalChainForecastStore newMemoryApprovalChainForecastStore() {
        return new MemoryApprovalChainForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainForecastStore newCachedApprovalChainForecastStore(ApprovalChainForecastStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainForecastStore(
                inner,
                Caches.<ApprovalChainForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainForecast> findApprovalChainForecasts(ApprovalChainForecastStore store, ApprovalChainForecastQuery query) {
        return query.apply(store.list());
    }
}
