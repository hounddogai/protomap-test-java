package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCappedLiquidityRollupStore implements CappedLiquidityRollupStore {
    private final CappedLiquidityRollupStore inner;
    private final TtlCache<CappedLiquidityRollup> cache;
    private int hits;
    private int misses;

    public CachedCappedLiquidityRollupStore(
            CappedLiquidityRollupStore inner,
            TtlCache<CappedLiquidityRollup> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CappedLiquidityRollupStore getInner() {
        return inner;
    }

    public TtlCache<CappedLiquidityRollup> getCache() {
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
    public Optional<CappedLiquidityRollup> find(String code) {
        CappedLiquidityRollup hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CappedLiquidityRollup found = inner.find(code).orElse(null);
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
    public void save(CappedLiquidityRollup item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CappedLiquidityRollup> list() {
        return inner.list();
    }
}
