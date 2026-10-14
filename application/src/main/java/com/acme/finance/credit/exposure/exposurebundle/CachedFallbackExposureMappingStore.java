package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedFallbackExposureMappingStore implements FallbackExposureMappingStore {
    private final FallbackExposureMappingStore inner;
    private final TtlCache<FallbackExposureMapping> cache;
    private int hits;
    private int misses;

    public CachedFallbackExposureMappingStore(
            FallbackExposureMappingStore inner,
            TtlCache<FallbackExposureMapping> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public FallbackExposureMappingStore getInner() {
        return inner;
    }

    public TtlCache<FallbackExposureMapping> getCache() {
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
    public Optional<FallbackExposureMapping> find(String code) {
        FallbackExposureMapping hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            FallbackExposureMapping found = inner.find(code).orElse(null);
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
    public void save(FallbackExposureMapping item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<FallbackExposureMapping> list() {
        return inner.list();
    }
}
