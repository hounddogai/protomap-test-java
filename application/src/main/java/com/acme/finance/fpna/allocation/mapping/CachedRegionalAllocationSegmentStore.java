package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRegionalAllocationSegmentStore implements RegionalAllocationSegmentStore {
    private final RegionalAllocationSegmentStore inner;
    private final TtlCache<RegionalAllocationSegment> cache;
    private int hits;
    private int misses;

    public CachedRegionalAllocationSegmentStore(
            RegionalAllocationSegmentStore inner,
            TtlCache<RegionalAllocationSegment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RegionalAllocationSegmentStore getInner() {
        return inner;
    }

    public TtlCache<RegionalAllocationSegment> getCache() {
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
    public Optional<RegionalAllocationSegment> find(String code) {
        RegionalAllocationSegment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RegionalAllocationSegment found = inner.find(code).orElse(null);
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
    public void save(RegionalAllocationSegment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RegionalAllocationSegment> list() {
        return inner.list();
    }
}
