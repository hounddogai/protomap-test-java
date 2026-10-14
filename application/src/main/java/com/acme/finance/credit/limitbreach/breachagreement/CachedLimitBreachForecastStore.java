package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLimitBreachForecastStore implements LimitBreachForecastStore {
    private final LimitBreachForecastStore inner;
    private final TtlCache<LimitBreachForecast> cache;
    private int hits;
    private int misses;

    public CachedLimitBreachForecastStore(
            LimitBreachForecastStore inner,
            TtlCache<LimitBreachForecast> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LimitBreachForecastStore getInner() {
        return inner;
    }

    public TtlCache<LimitBreachForecast> getCache() {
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
    public Optional<LimitBreachForecast> find(String code) {
        LimitBreachForecast hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LimitBreachForecast found = inner.find(code).orElse(null);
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
    public void save(LimitBreachForecast item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LimitBreachForecast> list() {
        return inner.list();
    }
}
