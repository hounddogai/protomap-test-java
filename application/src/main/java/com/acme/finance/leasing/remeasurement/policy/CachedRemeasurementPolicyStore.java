package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRemeasurementPolicyStore implements RemeasurementPolicyStore {
    private final RemeasurementPolicyStore inner;
    private final TtlCache<RemeasurementPolicy> cache;
    private int hits;
    private int misses;

    public CachedRemeasurementPolicyStore(
            RemeasurementPolicyStore inner,
            TtlCache<RemeasurementPolicy> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RemeasurementPolicyStore getInner() {
        return inner;
    }

    public TtlCache<RemeasurementPolicy> getCache() {
        return cache;
    }

    public int getHits() {
        return hits;
    }

    public void setHits(int hits) {
        this.hits = hits;
    }

    public int getMisses() {
        return misses;
    }

    public void setMisses(int misses) {
        this.misses = misses;
    }

    @Override
    public Optional<RemeasurementPolicy> find(String code) {
        RemeasurementPolicy hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RemeasurementPolicy found = inner.find(code).orElse(null);
            if (found == null) {
                return Optional.empty();
            }
            cache.put(code, found);
            return Optional.of(found);
        }
        this.hits += 1;
        return Optional.of(hit);
    }

    @Override
    public void save(RemeasurementPolicy item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RemeasurementPolicy> list() {
        return inner.list();
    }
}
