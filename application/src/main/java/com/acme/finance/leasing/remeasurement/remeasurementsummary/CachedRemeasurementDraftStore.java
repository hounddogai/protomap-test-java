package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRemeasurementDraftStore implements RemeasurementDraftStore {
    private final RemeasurementDraftStore inner;
    private final TtlCache<RemeasurementDraft> cache;
    private int hits;
    private int misses;

    public CachedRemeasurementDraftStore(
            RemeasurementDraftStore inner,
            TtlCache<RemeasurementDraft> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RemeasurementDraftStore getInner() {
        return inner;
    }

    public TtlCache<RemeasurementDraft> getCache() {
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
    public Optional<RemeasurementDraft> find(String code) {
        RemeasurementDraft hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RemeasurementDraft found = inner.find(code).orElse(null);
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
    public void save(RemeasurementDraft item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RemeasurementDraft> list() {
        return inner.list();
    }
}
