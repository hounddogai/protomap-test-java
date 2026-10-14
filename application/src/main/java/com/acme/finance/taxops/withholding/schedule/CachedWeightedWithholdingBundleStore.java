package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedWeightedWithholdingBundleStore implements WeightedWithholdingBundleStore {
    private final WeightedWithholdingBundleStore inner;
    private final TtlCache<WeightedWithholdingBundle> cache;
    private int hits;
    private int misses;

    public CachedWeightedWithholdingBundleStore(
            WeightedWithholdingBundleStore inner,
            TtlCache<WeightedWithholdingBundle> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public WeightedWithholdingBundleStore getInner() {
        return inner;
    }

    public TtlCache<WeightedWithholdingBundle> getCache() {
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
    public Optional<WeightedWithholdingBundle> find(String code) {
        WeightedWithholdingBundle hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            WeightedWithholdingBundle found = inner.find(code).orElse(null);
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
    public void save(WeightedWithholdingBundle item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<WeightedWithholdingBundle> list() {
        return inner.list();
    }
}
