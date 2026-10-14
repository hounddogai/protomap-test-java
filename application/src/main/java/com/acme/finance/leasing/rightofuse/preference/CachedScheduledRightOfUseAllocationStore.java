package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScheduledRightOfUseAllocationStore implements ScheduledRightOfUseAllocationStore {
    private final ScheduledRightOfUseAllocationStore inner;
    private final TtlCache<ScheduledRightOfUseAllocation> cache;
    private int hits;
    private int misses;

    public CachedScheduledRightOfUseAllocationStore(
            ScheduledRightOfUseAllocationStore inner,
            TtlCache<ScheduledRightOfUseAllocation> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScheduledRightOfUseAllocationStore getInner() {
        return inner;
    }

    public TtlCache<ScheduledRightOfUseAllocation> getCache() {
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
    public Optional<ScheduledRightOfUseAllocation> find(String code) {
        ScheduledRightOfUseAllocation hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScheduledRightOfUseAllocation found = inner.find(code).orElse(null);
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
    public void save(ScheduledRightOfUseAllocation item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScheduledRightOfUseAllocation> list() {
        return inner.list();
    }
}
