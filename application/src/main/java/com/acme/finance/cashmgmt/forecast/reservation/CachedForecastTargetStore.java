package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedForecastTargetStore implements ForecastTargetStore {
    private final ForecastTargetStore inner;
    private final TtlCache<ForecastTarget> cache;
    private int hits;
    private int misses;

    public CachedForecastTargetStore(ForecastTargetStore inner, TtlCache<ForecastTarget> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ForecastTargetStore getInner() {
        return inner;
    }

    public TtlCache<ForecastTarget> getCache() {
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
    public Optional<ForecastTarget> find(String code) {
        ForecastTarget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ForecastTarget found = inner.find(code).orElse(null);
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
    public void save(ForecastTarget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ForecastTarget> list() {
        return inner.list();
    }
}
