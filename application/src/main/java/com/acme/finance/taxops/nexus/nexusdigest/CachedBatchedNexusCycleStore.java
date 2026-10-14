package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedBatchedNexusCycleStore implements BatchedNexusCycleStore {
    private final BatchedNexusCycleStore inner;
    private final TtlCache<BatchedNexusCycle> cache;
    private int hits;
    private int misses;

    public CachedBatchedNexusCycleStore(
            BatchedNexusCycleStore inner,
            TtlCache<BatchedNexusCycle> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public BatchedNexusCycleStore getInner() {
        return inner;
    }

    public TtlCache<BatchedNexusCycle> getCache() {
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
    public Optional<BatchedNexusCycle> find(String code) {
        BatchedNexusCycle hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            BatchedNexusCycle found = inner.find(code).orElse(null);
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
    public void save(BatchedNexusCycle item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<BatchedNexusCycle> list() {
        return inner.list();
    }
}
