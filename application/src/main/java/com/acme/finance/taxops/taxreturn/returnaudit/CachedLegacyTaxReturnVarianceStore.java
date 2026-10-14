package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLegacyTaxReturnVarianceStore implements LegacyTaxReturnVarianceStore {
    private final LegacyTaxReturnVarianceStore inner;
    private final TtlCache<LegacyTaxReturnVariance> cache;
    private int hits;
    private int misses;

    public CachedLegacyTaxReturnVarianceStore(
            LegacyTaxReturnVarianceStore inner,
            TtlCache<LegacyTaxReturnVariance> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LegacyTaxReturnVarianceStore getInner() {
        return inner;
    }

    public TtlCache<LegacyTaxReturnVariance> getCache() {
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
    public Optional<LegacyTaxReturnVariance> find(String code) {
        LegacyTaxReturnVariance hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LegacyTaxReturnVariance found = inner.find(code).orElse(null);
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
    public void save(LegacyTaxReturnVariance item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LegacyTaxReturnVariance> list() {
        return inner.list();
    }
}
