package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedTaxReturnAgreementStore implements TaxReturnAgreementStore {
    private final TaxReturnAgreementStore inner;
    private final TtlCache<TaxReturnAgreement> cache;
    private int hits;
    private int misses;

    public CachedTaxReturnAgreementStore(
            TaxReturnAgreementStore inner,
            TtlCache<TaxReturnAgreement> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public TaxReturnAgreementStore getInner() {
        return inner;
    }

    public TtlCache<TaxReturnAgreement> getCache() {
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
    public Optional<TaxReturnAgreement> find(String code) {
        TaxReturnAgreement hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            TaxReturnAgreement found = inner.find(code).orElse(null);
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
    public void save(TaxReturnAgreement item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<TaxReturnAgreement> list() {
        return inner.list();
    }
}
