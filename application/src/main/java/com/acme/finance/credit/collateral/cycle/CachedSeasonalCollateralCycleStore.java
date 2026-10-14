package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedSeasonalCollateralCycleStore implements SeasonalCollateralCycleStore {
    private final SeasonalCollateralCycleStore inner;
    private final TtlCache<SeasonalCollateralCycle> cache;
    private int hits;
    private int misses;

    public CachedSeasonalCollateralCycleStore(
            SeasonalCollateralCycleStore inner,
            TtlCache<SeasonalCollateralCycle> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public SeasonalCollateralCycleStore getInner() {
        return inner;
    }

    public TtlCache<SeasonalCollateralCycle> getCache() {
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
    public Optional<SeasonalCollateralCycle> find(String code) {
        SeasonalCollateralCycle hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            SeasonalCollateralCycle found = inner.find(code).orElse(null);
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
    public void save(SeasonalCollateralCycle item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<SeasonalCollateralCycle> list() {
        return inner.list();
    }
}
