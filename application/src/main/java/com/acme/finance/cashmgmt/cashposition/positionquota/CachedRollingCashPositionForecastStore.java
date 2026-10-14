package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRollingCashPositionForecastStore implements RollingCashPositionForecastStore {
    private final RollingCashPositionForecastStore inner;
    private final TtlCache<RollingCashPositionForecast> cache;
    private int hits;
    private int misses;

    public CachedRollingCashPositionForecastStore(
            RollingCashPositionForecastStore inner,
            TtlCache<RollingCashPositionForecast> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RollingCashPositionForecastStore getInner() {
        return inner;
    }

    public TtlCache<RollingCashPositionForecast> getCache() {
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
    public Optional<RollingCashPositionForecast> find(String code) {
        RollingCashPositionForecast hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RollingCashPositionForecast found = inner.find(code).orElse(null);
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
    public void save(RollingCashPositionForecast item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RollingCashPositionForecast> list() {
        return inner.list();
    }
}
