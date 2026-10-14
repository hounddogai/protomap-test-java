package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedDefaultCommitmentForecastStore implements DefaultCommitmentForecastStore {
    private final DefaultCommitmentForecastStore inner;
    private final TtlCache<DefaultCommitmentForecast> cache;
    private int hits;
    private int misses;

    public CachedDefaultCommitmentForecastStore(
            DefaultCommitmentForecastStore inner,
            TtlCache<DefaultCommitmentForecast> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public DefaultCommitmentForecastStore getInner() {
        return inner;
    }

    public TtlCache<DefaultCommitmentForecast> getCache() {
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
    public Optional<DefaultCommitmentForecast> find(String code) {
        DefaultCommitmentForecast hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            DefaultCommitmentForecast found = inner.find(code).orElse(null);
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
    public void save(DefaultCommitmentForecast item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<DefaultCommitmentForecast> list() {
        return inner.list();
    }
}
