package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementAgreementStores {
    private BankStatementAgreementStores() {}

    public static BankStatementAgreementStore newMemoryBankStatementAgreementStore() {
        return new MemoryBankStatementAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementAgreementStore newCachedBankStatementAgreementStore(BankStatementAgreementStore inner, int ttl, Clock clock) {
        return new CachedBankStatementAgreementStore(
                inner,
                Caches.<BankStatementAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementAgreement> findBankStatementAgreements(BankStatementAgreementStore store, BankStatementAgreementQuery query) {
        return query.apply(store.list());
    }
}
