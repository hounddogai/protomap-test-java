package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAllocationRollupStore implements AllocationRollupStore {
    private final AllocationRollupStore inner;
    private final TtlCache<AllocationRollup> cache;
    private int hits;
    private int misses;

    public CachedAllocationRollupStore(
            AllocationRollupStore inner,
            TtlCache<AllocationRollup> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AllocationRollupStore getInner() {
        return inner;
    }

    public TtlCache<AllocationRollup> getCache() {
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
    public Optional<AllocationRollup> find(String code) {
        AllocationRollup hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AllocationRollup found = inner.find(code).orElse(null);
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
    public void save(AllocationRollup item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AllocationRollup> list() {
        return inner.list();
    }
}
