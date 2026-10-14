package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPerformanceObligationWindowStore implements PerformanceObligationWindowStore {
    private final PerformanceObligationWindowStore inner;
    private final TtlCache<PerformanceObligationWindow> cache;
    private int hits;
    private int misses;

    public CachedPerformanceObligationWindowStore(
            PerformanceObligationWindowStore inner,
            TtlCache<PerformanceObligationWindow> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PerformanceObligationWindowStore getInner() {
        return inner;
    }

    public TtlCache<PerformanceObligationWindow> getCache() {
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
    public Optional<PerformanceObligationWindow> find(String code) {
        PerformanceObligationWindow hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PerformanceObligationWindow found = inner.find(code).orElse(null);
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
    public void save(PerformanceObligationWindow item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PerformanceObligationWindow> list() {
        return inner.list();
    }
}
