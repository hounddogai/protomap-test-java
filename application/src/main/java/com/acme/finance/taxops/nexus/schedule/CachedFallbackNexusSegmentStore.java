package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedFallbackNexusSegmentStore implements FallbackNexusSegmentStore {
    private final FallbackNexusSegmentStore inner;
    private final TtlCache<FallbackNexusSegment> cache;
    private int hits;
    private int misses;

    public CachedFallbackNexusSegmentStore(
            FallbackNexusSegmentStore inner,
            TtlCache<FallbackNexusSegment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public FallbackNexusSegmentStore getInner() {
        return inner;
    }

    public TtlCache<FallbackNexusSegment> getCache() {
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
    public Optional<FallbackNexusSegment> find(String code) {
        FallbackNexusSegment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            FallbackNexusSegment found = inner.find(code).orElse(null);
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
    public void save(FallbackNexusSegment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<FallbackNexusSegment> list() {
        return inner.list();
    }
}
