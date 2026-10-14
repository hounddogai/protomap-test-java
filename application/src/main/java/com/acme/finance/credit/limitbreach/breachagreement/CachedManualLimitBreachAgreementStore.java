package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedManualLimitBreachAgreementStore implements ManualLimitBreachAgreementStore {
    private final ManualLimitBreachAgreementStore inner;
    private final TtlCache<ManualLimitBreachAgreement> cache;
    private int hits;
    private int misses;

    public CachedManualLimitBreachAgreementStore(
            ManualLimitBreachAgreementStore inner,
            TtlCache<ManualLimitBreachAgreement> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ManualLimitBreachAgreementStore getInner() {
        return inner;
    }

    public TtlCache<ManualLimitBreachAgreement> getCache() {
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
    public Optional<ManualLimitBreachAgreement> find(String code) {
        ManualLimitBreachAgreement hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ManualLimitBreachAgreement found = inner.find(code).orElse(null);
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
    public void save(ManualLimitBreachAgreement item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ManualLimitBreachAgreement> list() {
        return inner.list();
    }
}
