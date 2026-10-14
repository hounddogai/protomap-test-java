package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedManualAmortizationClaimStore implements ManualAmortizationClaimStore {
    private final ManualAmortizationClaimStore inner;
    private final TtlCache<ManualAmortizationClaim> cache;
    private int hits;
    private int misses;

    public CachedManualAmortizationClaimStore(
            ManualAmortizationClaimStore inner,
            TtlCache<ManualAmortizationClaim> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ManualAmortizationClaimStore getInner() {
        return inner;
    }

    public TtlCache<ManualAmortizationClaim> getCache() {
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
    public Optional<ManualAmortizationClaim> find(String code) {
        ManualAmortizationClaim hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ManualAmortizationClaim found = inner.find(code).orElse(null);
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
    public void save(ManualAmortizationClaim item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ManualAmortizationClaim> list() {
        return inner.list();
    }
}
