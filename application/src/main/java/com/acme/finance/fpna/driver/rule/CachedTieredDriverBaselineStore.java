package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedTieredDriverBaselineStore implements TieredDriverBaselineStore {
    private final TieredDriverBaselineStore inner;
    private final TtlCache<TieredDriverBaseline> cache;
    private int hits;
    private int misses;

    public CachedTieredDriverBaselineStore(
            TieredDriverBaselineStore inner,
            TtlCache<TieredDriverBaseline> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public TieredDriverBaselineStore getInner() {
        return inner;
    }

    public TtlCache<TieredDriverBaseline> getCache() {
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
    public Optional<TieredDriverBaseline> find(String code) {
        TieredDriverBaseline hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            TieredDriverBaseline found = inner.find(code).orElse(null);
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
    public void save(TieredDriverBaseline item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<TieredDriverBaseline> list() {
        return inner.list();
    }
}
