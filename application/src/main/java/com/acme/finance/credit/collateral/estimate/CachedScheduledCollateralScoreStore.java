package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScheduledCollateralScoreStore implements ScheduledCollateralScoreStore {
    private final ScheduledCollateralScoreStore inner;
    private final TtlCache<ScheduledCollateralScore> cache;
    private int hits;
    private int misses;

    public CachedScheduledCollateralScoreStore(
            ScheduledCollateralScoreStore inner,
            TtlCache<ScheduledCollateralScore> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScheduledCollateralScoreStore getInner() {
        return inner;
    }

    public TtlCache<ScheduledCollateralScore> getCache() {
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
    public Optional<ScheduledCollateralScore> find(String code) {
        ScheduledCollateralScore hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScheduledCollateralScore found = inner.find(code).orElse(null);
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
    public void save(ScheduledCollateralScore item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScheduledCollateralScore> list() {
        return inner.list();
    }
}
