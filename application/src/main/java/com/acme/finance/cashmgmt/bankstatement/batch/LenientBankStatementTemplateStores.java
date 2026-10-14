package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientBankStatementTemplateStores {
    private LenientBankStatementTemplateStores() {}

    public static LenientBankStatementTemplateStore newMemoryLenientBankStatementTemplateStore() {
        return new MemoryLenientBankStatementTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientBankStatementTemplateStore newCachedLenientBankStatementTemplateStore(LenientBankStatementTemplateStore inner, int ttl, Clock clock) {
        return new CachedLenientBankStatementTemplateStore(
                inner,
                Caches.<LenientBankStatementTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientBankStatementTemplate> findLenientBankStatementTemplates(LenientBankStatementTemplateStore store, LenientBankStatementTemplateQuery query) {
        return query.apply(store.list());
    }
}
