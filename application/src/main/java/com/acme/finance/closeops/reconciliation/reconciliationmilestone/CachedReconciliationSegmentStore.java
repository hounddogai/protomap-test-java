package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedReconciliationSegmentStore implements ReconciliationSegmentStore {
    private final ReconciliationSegmentStore inner;
    private final TtlCache<ReconciliationSegment> cache;
    private int hits;
    private int misses;

    public CachedReconciliationSegmentStore(
            ReconciliationSegmentStore inner,
            TtlCache<ReconciliationSegment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ReconciliationSegmentStore getInner() {
        return inner;
    }

    public TtlCache<ReconciliationSegment> getCache() {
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
    public Optional<ReconciliationSegment> find(String code) {
        ReconciliationSegment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ReconciliationSegment found = inner.find(code).orElse(null);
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
    public void save(ReconciliationSegment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ReconciliationSegment> list() {
        return inner.list();
    }
}
