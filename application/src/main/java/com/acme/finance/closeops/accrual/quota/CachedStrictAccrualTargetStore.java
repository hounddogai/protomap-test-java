package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedStrictAccrualTargetStore implements StrictAccrualTargetStore {
    private final StrictAccrualTargetStore inner;
    private final TtlCache<StrictAccrualTarget> cache;
    private int hits;
    private int misses;

    public CachedStrictAccrualTargetStore(
            StrictAccrualTargetStore inner,
            TtlCache<StrictAccrualTarget> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public StrictAccrualTargetStore getInner() {
        return inner;
    }

    public TtlCache<StrictAccrualTarget> getCache() {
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
    public Optional<StrictAccrualTarget> find(String code) {
        StrictAccrualTarget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            StrictAccrualTarget found = inner.find(code).orElse(null);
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
    public void save(StrictAccrualTarget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<StrictAccrualTarget> list() {
        return inner.list();
    }
}
