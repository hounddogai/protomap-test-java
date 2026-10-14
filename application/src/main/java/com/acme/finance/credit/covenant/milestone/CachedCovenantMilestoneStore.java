package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCovenantMilestoneStore implements CovenantMilestoneStore {
    private final CovenantMilestoneStore inner;
    private final TtlCache<CovenantMilestone> cache;
    private int hits;
    private int misses;

    public CachedCovenantMilestoneStore(
            CovenantMilestoneStore inner,
            TtlCache<CovenantMilestone> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CovenantMilestoneStore getInner() {
        return inner;
    }

    public TtlCache<CovenantMilestone> getCache() {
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
    public Optional<CovenantMilestone> find(String code) {
        CovenantMilestone hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CovenantMilestone found = inner.find(code).orElse(null);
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
    public void save(CovenantMilestone item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CovenantMilestone> list() {
        return inner.list();
    }
}
