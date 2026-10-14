package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedExposureRequestStore implements ExposureRequestStore {
    private final ExposureRequestStore inner;
    private final TtlCache<ExposureRequest> cache;
    private int hits;
    private int misses;

    public CachedExposureRequestStore(
            ExposureRequestStore inner,
            TtlCache<ExposureRequest> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ExposureRequestStore getInner() {
        return inner;
    }

    public TtlCache<ExposureRequest> getCache() {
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
    public Optional<ExposureRequest> find(String code) {
        ExposureRequest hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ExposureRequest found = inner.find(code).orElse(null);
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
    public void save(ExposureRequest item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ExposureRequest> list() {
        return inner.list();
    }
}
