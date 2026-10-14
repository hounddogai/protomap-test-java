package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPoolTargetStore implements PoolTargetStore {
    private final PoolTargetStore inner;
    private final TtlCache<PoolTarget> cache;
    private int hits;
    private int misses;

    public CachedPoolTargetStore(PoolTargetStore inner, TtlCache<PoolTarget> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PoolTargetStore getInner() {
        return inner;
    }

    public TtlCache<PoolTarget> getCache() {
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
    public Optional<PoolTarget> find(String code) {
        PoolTarget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PoolTarget found = inner.find(code).orElse(null);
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
    public void save(PoolTarget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PoolTarget> list() {
        return inner.list();
    }
}
