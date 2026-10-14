package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPrimaryAccrualAssignmentStore implements PrimaryAccrualAssignmentStore {
    private final PrimaryAccrualAssignmentStore inner;
    private final TtlCache<PrimaryAccrualAssignment> cache;
    private int hits;
    private int misses;

    public CachedPrimaryAccrualAssignmentStore(
            PrimaryAccrualAssignmentStore inner,
            TtlCache<PrimaryAccrualAssignment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PrimaryAccrualAssignmentStore getInner() {
        return inner;
    }

    public TtlCache<PrimaryAccrualAssignment> getCache() {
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
    public Optional<PrimaryAccrualAssignment> find(String code) {
        PrimaryAccrualAssignment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PrimaryAccrualAssignment found = inner.find(code).orElse(null);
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
    public void save(PrimaryAccrualAssignment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PrimaryAccrualAssignment> list() {
        return inner.list();
    }
}
