package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRegionalCollateralAgreementStore implements RegionalCollateralAgreementStore {
    private final RegionalCollateralAgreementStore inner;
    private final TtlCache<RegionalCollateralAgreement> cache;
    private int hits;
    private int misses;

    public CachedRegionalCollateralAgreementStore(
            RegionalCollateralAgreementStore inner,
            TtlCache<RegionalCollateralAgreement> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RegionalCollateralAgreementStore getInner() {
        return inner;
    }

    public TtlCache<RegionalCollateralAgreement> getCache() {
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
    public Optional<RegionalCollateralAgreement> find(String code) {
        RegionalCollateralAgreement hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RegionalCollateralAgreement found = inner.find(code).orElse(null);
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
    public void save(RegionalCollateralAgreement item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RegionalCollateralAgreement> list() {
        return inner.list();
    }
}
