package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCappedVarianceItemStore implements CappedVarianceItemStore {
    private final CappedVarianceItemStore inner;
    private final TtlCache<CappedVarianceItem> cache;
    private int hits;
    private int misses;

    public CachedCappedVarianceItemStore(
            CappedVarianceItemStore inner,
            TtlCache<CappedVarianceItem> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CappedVarianceItemStore getInner() {
        return inner;
    }

    public TtlCache<CappedVarianceItem> getCache() {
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
    public Optional<CappedVarianceItem> find(String code) {
        CappedVarianceItem hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CappedVarianceItem found = inner.find(code).orElse(null);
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
    public void save(CappedVarianceItem item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CappedVarianceItem> list() {
        return inner.list();
    }
}
