package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRemeasurementSummaryStore implements RemeasurementSummaryStore {
    private final RemeasurementSummaryStore inner;
    private final TtlCache<RemeasurementSummary> cache;
    private int hits;
    private int misses;

    public CachedRemeasurementSummaryStore(
            RemeasurementSummaryStore inner,
            TtlCache<RemeasurementSummary> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RemeasurementSummaryStore getInner() {
        return inner;
    }

    public TtlCache<RemeasurementSummary> getCache() {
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
    public Optional<RemeasurementSummary> find(String code) {
        RemeasurementSummary hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RemeasurementSummary found = inner.find(code).orElse(null);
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
    public void save(RemeasurementSummary item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RemeasurementSummary> list() {
        return inner.list();
    }
}
