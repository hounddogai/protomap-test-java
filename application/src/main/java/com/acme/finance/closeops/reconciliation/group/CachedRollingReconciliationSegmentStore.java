package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRollingReconciliationSegmentStore implements RollingReconciliationSegmentStore {
    private final RollingReconciliationSegmentStore inner;
    private final TtlCache<RollingReconciliationSegment> cache;
    private int hits;
    private int misses;

    public CachedRollingReconciliationSegmentStore(
            RollingReconciliationSegmentStore inner,
            TtlCache<RollingReconciliationSegment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RollingReconciliationSegmentStore getInner() {
        return inner;
    }

    public TtlCache<RollingReconciliationSegment> getCache() {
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
    public Optional<RollingReconciliationSegment> find(String code) {
        RollingReconciliationSegment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RollingReconciliationSegment found = inner.find(code).orElse(null);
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
    public void save(RollingReconciliationSegment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RollingReconciliationSegment> list() {
        return inner.list();
    }
}
