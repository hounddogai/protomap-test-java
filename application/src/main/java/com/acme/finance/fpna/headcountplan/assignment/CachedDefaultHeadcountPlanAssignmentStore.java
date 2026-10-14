package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedDefaultHeadcountPlanAssignmentStore implements DefaultHeadcountPlanAssignmentStore {
    private final DefaultHeadcountPlanAssignmentStore inner;
    private final TtlCache<DefaultHeadcountPlanAssignment> cache;
    private int hits;
    private int misses;

    public CachedDefaultHeadcountPlanAssignmentStore(
            DefaultHeadcountPlanAssignmentStore inner,
            TtlCache<DefaultHeadcountPlanAssignment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public DefaultHeadcountPlanAssignmentStore getInner() {
        return inner;
    }

    public TtlCache<DefaultHeadcountPlanAssignment> getCache() {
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
    public Optional<DefaultHeadcountPlanAssignment> find(String code) {
        DefaultHeadcountPlanAssignment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            DefaultHeadcountPlanAssignment found = inner.find(code).orElse(null);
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
    public void save(DefaultHeadcountPlanAssignment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<DefaultHeadcountPlanAssignment> list() {
        return inner.list();
    }
}
