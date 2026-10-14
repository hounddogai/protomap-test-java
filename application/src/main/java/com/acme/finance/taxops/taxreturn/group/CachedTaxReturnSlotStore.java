package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedTaxReturnSlotStore implements TaxReturnSlotStore {
    private final TaxReturnSlotStore inner;
    private final TtlCache<TaxReturnSlot> cache;
    private int hits;
    private int misses;

    public CachedTaxReturnSlotStore(TaxReturnSlotStore inner, TtlCache<TaxReturnSlot> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public TaxReturnSlotStore getInner() {
        return inner;
    }

    public TtlCache<TaxReturnSlot> getCache() {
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
    public Optional<TaxReturnSlot> find(String code) {
        TaxReturnSlot hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            TaxReturnSlot found = inner.find(code).orElse(null);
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
    public void save(TaxReturnSlot item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<TaxReturnSlot> list() {
        return inner.list();
    }
}
