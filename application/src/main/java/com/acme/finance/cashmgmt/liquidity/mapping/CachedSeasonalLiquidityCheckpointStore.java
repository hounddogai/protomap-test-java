package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedSeasonalLiquidityCheckpointStore implements SeasonalLiquidityCheckpointStore {
    private final SeasonalLiquidityCheckpointStore inner;
    private final TtlCache<SeasonalLiquidityCheckpoint> cache;
    private int hits;
    private int misses;

    public CachedSeasonalLiquidityCheckpointStore(
            SeasonalLiquidityCheckpointStore inner,
            TtlCache<SeasonalLiquidityCheckpoint> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public SeasonalLiquidityCheckpointStore getInner() {
        return inner;
    }

    public TtlCache<SeasonalLiquidityCheckpoint> getCache() {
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
    public Optional<SeasonalLiquidityCheckpoint> find(String code) {
        SeasonalLiquidityCheckpoint hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            SeasonalLiquidityCheckpoint found = inner.find(code).orElse(null);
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
    public void save(SeasonalLiquidityCheckpoint item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<SeasonalLiquidityCheckpoint> list() {
        return inner.list();
    }
}
