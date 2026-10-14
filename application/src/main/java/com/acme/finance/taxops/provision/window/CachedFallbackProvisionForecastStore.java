package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedFallbackProvisionForecastStore implements FallbackProvisionForecastStore {
    private final FallbackProvisionForecastStore inner;
    private final TtlCache<FallbackProvisionForecast> cache;
    private int hits;
    private int misses;

    public CachedFallbackProvisionForecastStore(
            FallbackProvisionForecastStore inner,
            TtlCache<FallbackProvisionForecast> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public FallbackProvisionForecastStore getInner() {
        return inner;
    }

    public TtlCache<FallbackProvisionForecast> getCache() {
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
    public Optional<FallbackProvisionForecast> find(String code) {
        FallbackProvisionForecast hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            FallbackProvisionForecast found = inner.find(code).orElse(null);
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
    public void save(FallbackProvisionForecast item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<FallbackProvisionForecast> list() {
        return inner.list();
    }
}
