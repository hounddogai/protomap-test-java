package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationRuleStores {
    private AttestationRuleStores() {}

    public static AttestationRuleStore newMemoryAttestationRuleStore() {
        return new MemoryAttestationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationRuleStore newCachedAttestationRuleStore(AttestationRuleStore inner, int ttl, Clock clock) {
        return new CachedAttestationRuleStore(inner, Caches.<AttestationRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AttestationRule> findAttestationRules(AttestationRuleStore store, AttestationRuleQuery query) {
        return query.apply(store.list());
    }
}
