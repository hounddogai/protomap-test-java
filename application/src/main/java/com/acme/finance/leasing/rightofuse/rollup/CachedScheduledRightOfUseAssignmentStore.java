package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScheduledRightOfUseAssignmentStore implements ScheduledRightOfUseAssignmentStore {
    private final ScheduledRightOfUseAssignmentStore inner;
    private final TtlCache<ScheduledRightOfUseAssignment> cache;
    private int hits;
    private int misses;

    public CachedScheduledRightOfUseAssignmentStore(
            ScheduledRightOfUseAssignmentStore inner,
            TtlCache<ScheduledRightOfUseAssignment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScheduledRightOfUseAssignmentStore getInner() {
        return inner;
    }

    public TtlCache<ScheduledRightOfUseAssignment> getCache() {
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
    public Optional<ScheduledRightOfUseAssignment> find(String code) {
        ScheduledRightOfUseAssignment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScheduledRightOfUseAssignment found = inner.find(code).orElse(null);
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
    public void save(ScheduledRightOfUseAssignment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScheduledRightOfUseAssignment> list() {
        return inner.list();
    }
}
