package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementTemplateStores {
    private BankStatementTemplateStores() {}

    public static BankStatementTemplateStore newMemoryBankStatementTemplateStore() {
        return new MemoryBankStatementTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementTemplateStore newCachedBankStatementTemplateStore(BankStatementTemplateStore inner, int ttl, Clock clock) {
        return new CachedBankStatementTemplateStore(
                inner,
                Caches.<BankStatementTemplate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementTemplate> findBankStatementTemplates(BankStatementTemplateStore store, BankStatementTemplateQuery query) {
        return query.apply(store.list());
    }
}
