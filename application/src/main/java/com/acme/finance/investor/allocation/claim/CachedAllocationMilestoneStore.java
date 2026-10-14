package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAllocationMilestoneStore implements AllocationMilestoneStore {
    private final AllocationMilestoneStore inner;
    private final TtlCache<AllocationMilestone> cache;
    private int hits;
    private int misses;

    public CachedAllocationMilestoneStore(
            AllocationMilestoneStore inner,
            TtlCache<AllocationMilestone> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AllocationMilestoneStore getInner() {
        return inner;
    }

    public TtlCache<AllocationMilestone> getCache() {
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
    public Optional<AllocationMilestone> find(String code) {
        AllocationMilestone hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AllocationMilestone found = inner.find(code).orElse(null);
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
    public void save(AllocationMilestone item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AllocationMilestone> list() {
        return inner.list();
    }
}
