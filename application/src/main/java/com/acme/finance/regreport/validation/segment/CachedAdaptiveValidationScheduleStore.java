package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAdaptiveValidationScheduleStore implements AdaptiveValidationScheduleStore {
    private final AdaptiveValidationScheduleStore inner;
    private final TtlCache<AdaptiveValidationSchedule> cache;
    private int hits;
    private int misses;

    public CachedAdaptiveValidationScheduleStore(
            AdaptiveValidationScheduleStore inner,
            TtlCache<AdaptiveValidationSchedule> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AdaptiveValidationScheduleStore getInner() {
        return inner;
    }

    public TtlCache<AdaptiveValidationSchedule> getCache() {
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
    public Optional<AdaptiveValidationSchedule> find(String code) {
        AdaptiveValidationSchedule hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AdaptiveValidationSchedule found = inner.find(code).orElse(null);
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
    public void save(AdaptiveValidationSchedule item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AdaptiveValidationSchedule> list() {
        return inner.list();
    }
}
