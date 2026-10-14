package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRegionalConsolidationSnapshotStore implements RegionalConsolidationSnapshotStore {
    private final RegionalConsolidationSnapshotStore inner;
    private final TtlCache<RegionalConsolidationSnapshot> cache;
    private int hits;
    private int misses;

    public CachedRegionalConsolidationSnapshotStore(
            RegionalConsolidationSnapshotStore inner,
            TtlCache<RegionalConsolidationSnapshot> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RegionalConsolidationSnapshotStore getInner() {
        return inner;
    }

    public TtlCache<RegionalConsolidationSnapshot> getCache() {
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
    public Optional<RegionalConsolidationSnapshot> find(String code) {
        RegionalConsolidationSnapshot hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RegionalConsolidationSnapshot found = inner.find(code).orElse(null);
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
    public void save(RegionalConsolidationSnapshot item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RegionalConsolidationSnapshot> list() {
        return inner.list();
    }
}
