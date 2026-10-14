package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementProfileStores {
    private BankStatementProfileStores() {}

    public static BankStatementProfileStore newMemoryBankStatementProfileStore() {
        return new MemoryBankStatementProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementProfileStore newCachedBankStatementProfileStore(BankStatementProfileStore inner, int ttl, Clock clock) {
        return new CachedBankStatementProfileStore(
                inner,
                Caches.<BankStatementProfile>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementProfile> findBankStatementProfiles(BankStatementProfileStore store, BankStatementProfileQuery query) {
        return query.apply(store.list());
    }
}
