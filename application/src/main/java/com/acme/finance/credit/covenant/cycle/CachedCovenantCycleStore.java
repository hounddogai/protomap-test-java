package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCovenantCycleStore implements CovenantCycleStore {
    private final CovenantCycleStore inner;
    private final TtlCache<CovenantCycle> cache;
    private int hits;
    private int misses;

    public CachedCovenantCycleStore(CovenantCycleStore inner, TtlCache<CovenantCycle> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CovenantCycleStore getInner() {
        return inner;
    }

    public TtlCache<CovenantCycle> getCache() {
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
    public Optional<CovenantCycle> find(String code) {
        CovenantCycle hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CovenantCycle found = inner.find(code).orElse(null);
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
    public void save(CovenantCycle item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CovenantCycle> list() {
        return inner.list();
    }
}
