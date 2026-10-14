package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalBankStatementProfileStores {
    private GlobalBankStatementProfileStores() {}

    public static GlobalBankStatementProfileStore newMemoryGlobalBankStatementProfileStore() {
        return new MemoryGlobalBankStatementProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalBankStatementProfileStore newCachedGlobalBankStatementProfileStore(GlobalBankStatementProfileStore inner, int ttl, Clock clock) {
        return new CachedGlobalBankStatementProfileStore(
                inner,
                Caches.<GlobalBankStatementProfile>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalBankStatementProfile> findGlobalBankStatementProfiles(GlobalBankStatementProfileStore store, GlobalBankStatementProfileQuery query) {
        return query.apply(store.list());
    }
}
