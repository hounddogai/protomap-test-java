package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCreditLineEstimateStore implements CreditLineEstimateStore {
    private final CreditLineEstimateStore inner;
    private final TtlCache<CreditLineEstimate> cache;
    private int hits;
    private int misses;

    public CachedCreditLineEstimateStore(
            CreditLineEstimateStore inner,
            TtlCache<CreditLineEstimate> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CreditLineEstimateStore getInner() {
        return inner;
    }

    public TtlCache<CreditLineEstimate> getCache() {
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
    public Optional<CreditLineEstimate> find(String code) {
        CreditLineEstimate hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CreditLineEstimate found = inner.find(code).orElse(null);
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
    public void save(CreditLineEstimate item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CreditLineEstimate> list() {
        return inner.list();
    }
}
