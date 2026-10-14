package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedForecastReviewStore implements ForecastReviewStore {
    private final ForecastReviewStore inner;
    private final TtlCache<ForecastReview> cache;
    private int hits;
    private int misses;

    public CachedForecastReviewStore(ForecastReviewStore inner, TtlCache<ForecastReview> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ForecastReviewStore getInner() {
        return inner;
    }

    public TtlCache<ForecastReview> getCache() {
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
    public Optional<ForecastReview> find(String code) {
        ForecastReview hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ForecastReview found = inner.find(code).orElse(null);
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
    public void save(ForecastReview item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ForecastReview> list() {
        return inner.list();
    }
}
