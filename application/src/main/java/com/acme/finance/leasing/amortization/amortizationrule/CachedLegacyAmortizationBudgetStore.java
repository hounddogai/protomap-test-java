package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLegacyAmortizationBudgetStore implements LegacyAmortizationBudgetStore {
    private final LegacyAmortizationBudgetStore inner;
    private final TtlCache<LegacyAmortizationBudget> cache;
    private int hits;
    private int misses;

    public CachedLegacyAmortizationBudgetStore(
            LegacyAmortizationBudgetStore inner,
            TtlCache<LegacyAmortizationBudget> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LegacyAmortizationBudgetStore getInner() {
        return inner;
    }

    public TtlCache<LegacyAmortizationBudget> getCache() {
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
    public Optional<LegacyAmortizationBudget> find(String code) {
        LegacyAmortizationBudget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LegacyAmortizationBudget found = inner.find(code).orElse(null);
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
    public void save(LegacyAmortizationBudget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LegacyAmortizationBudget> list() {
        return inner.list();
    }
}
