package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedStrictDriverPlanStore implements StrictDriverPlanStore {
    private final StrictDriverPlanStore inner;
    private final TtlCache<StrictDriverPlan> cache;
    private int hits;
    private int misses;

    public CachedStrictDriverPlanStore(
            StrictDriverPlanStore inner,
            TtlCache<StrictDriverPlan> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public StrictDriverPlanStore getInner() {
        return inner;
    }

    public TtlCache<StrictDriverPlan> getCache() {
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
    public Optional<StrictDriverPlan> find(String code) {
        StrictDriverPlan hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            StrictDriverPlan found = inner.find(code).orElse(null);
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
    public void save(StrictDriverPlan item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<StrictDriverPlan> list() {
        return inner.list();
    }
}
