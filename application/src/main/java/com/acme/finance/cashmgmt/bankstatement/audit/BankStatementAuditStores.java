package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementAuditStores {
    private BankStatementAuditStores() {}

    public static BankStatementAuditStore newMemoryBankStatementAuditStore() {
        return new MemoryBankStatementAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementAuditStore newCachedBankStatementAuditStore(BankStatementAuditStore inner, int ttl, Clock clock) {
        return new CachedBankStatementAuditStore(inner, Caches.<BankStatementAudit>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BankStatementAudit> findBankStatementAudits(BankStatementAuditStore store, BankStatementAuditQuery query) {
        return query.apply(store.list());
    }
}
