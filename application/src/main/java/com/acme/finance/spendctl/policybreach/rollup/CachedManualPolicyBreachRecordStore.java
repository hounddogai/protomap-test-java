package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedManualPolicyBreachRecordStore implements ManualPolicyBreachRecordStore {
    private final ManualPolicyBreachRecordStore inner;
    private final TtlCache<ManualPolicyBreachRecord> cache;
    private int hits;
    private int misses;

    public CachedManualPolicyBreachRecordStore(
            ManualPolicyBreachRecordStore inner,
            TtlCache<ManualPolicyBreachRecord> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ManualPolicyBreachRecordStore getInner() {
        return inner;
    }

    public TtlCache<ManualPolicyBreachRecord> getCache() {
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
    public Optional<ManualPolicyBreachRecord> find(String code) {
        ManualPolicyBreachRecord hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ManualPolicyBreachRecord found = inner.find(code).orElse(null);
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
    public void save(ManualPolicyBreachRecord item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ManualPolicyBreachRecord> list() {
        return inner.list();
    }
}
