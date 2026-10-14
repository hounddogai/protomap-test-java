package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedForecastReservationStore implements ForecastReservationStore {
    private final ForecastReservationStore inner;
    private final TtlCache<ForecastReservation> cache;
    private int hits;
    private int misses;

    public CachedForecastReservationStore(
            ForecastReservationStore inner,
            TtlCache<ForecastReservation> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ForecastReservationStore getInner() {
        return inner;
    }

    public TtlCache<ForecastReservation> getCache() {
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
    public Optional<ForecastReservation> find(String code) {
        ForecastReservation hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ForecastReservation found = inner.find(code).orElse(null);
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
    public void save(ForecastReservation item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ForecastReservation> list() {
        return inner.list();
    }
}
