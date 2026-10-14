package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementQuotaStores {
    private BankStatementQuotaStores() {}

    public static BankStatementQuotaStore newMemoryBankStatementQuotaStore() {
        return new MemoryBankStatementQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementQuotaStore newCachedBankStatementQuotaStore(BankStatementQuotaStore inner, int ttl, Clock clock) {
        return new CachedBankStatementQuotaStore(inner, Caches.<BankStatementQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<BankStatementQuota> findBankStatementQuotas(BankStatementQuotaStore store, BankStatementQuotaQuery query) {
        return query.apply(store.list());
    }
}
