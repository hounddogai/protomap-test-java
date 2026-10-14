package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedDefaultTaxLotMappingStore implements DefaultTaxLotMappingStore {
    private final DefaultTaxLotMappingStore inner;
    private final TtlCache<DefaultTaxLotMapping> cache;
    private int hits;
    private int misses;

    public CachedDefaultTaxLotMappingStore(
            DefaultTaxLotMappingStore inner,
            TtlCache<DefaultTaxLotMapping> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public DefaultTaxLotMappingStore getInner() {
        return inner;
    }

    public TtlCache<DefaultTaxLotMapping> getCache() {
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
    public Optional<DefaultTaxLotMapping> find(String code) {
        DefaultTaxLotMapping hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            DefaultTaxLotMapping found = inner.find(code).orElse(null);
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
    public void save(DefaultTaxLotMapping item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<DefaultTaxLotMapping> list() {
        return inner.list();
    }
}
