package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedTaxReturnBudgetStore implements TaxReturnBudgetStore {
    private final TaxReturnBudgetStore inner;
    private final TtlCache<TaxReturnBudget> cache;
    private int hits;
    private int misses;

    public CachedTaxReturnBudgetStore(
            TaxReturnBudgetStore inner,
            TtlCache<TaxReturnBudget> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public TaxReturnBudgetStore getInner() {
        return inner;
    }

    public TtlCache<TaxReturnBudget> getCache() {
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
    public Optional<TaxReturnBudget> find(String code) {
        TaxReturnBudget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            TaxReturnBudget found = inner.find(code).orElse(null);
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
    public void save(TaxReturnBudget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<TaxReturnBudget> list() {
        return inner.list();
    }
}
