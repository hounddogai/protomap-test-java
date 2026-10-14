package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCovenantBatchStore implements CovenantBatchStore {
    private final CovenantBatchStore inner;
    private final TtlCache<CovenantBatch> cache;
    private int hits;
    private int misses;

    public CachedCovenantBatchStore(CovenantBatchStore inner, TtlCache<CovenantBatch> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CovenantBatchStore getInner() {
        return inner;
    }

    public TtlCache<CovenantBatch> getCache() {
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
    public Optional<CovenantBatch> find(String code) {
        CovenantBatch hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CovenantBatch found = inner.find(code).orElse(null);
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
    public void save(CovenantBatch item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CovenantBatch> list() {
        return inner.list();
    }
}
