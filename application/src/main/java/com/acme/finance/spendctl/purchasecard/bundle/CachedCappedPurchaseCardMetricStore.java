package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCappedPurchaseCardMetricStore implements CappedPurchaseCardMetricStore {
    private final CappedPurchaseCardMetricStore inner;
    private final TtlCache<CappedPurchaseCardMetric> cache;
    private int hits;
    private int misses;

    public CachedCappedPurchaseCardMetricStore(
            CappedPurchaseCardMetricStore inner,
            TtlCache<CappedPurchaseCardMetric> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CappedPurchaseCardMetricStore getInner() {
        return inner;
    }

    public TtlCache<CappedPurchaseCardMetric> getCache() {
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
    public Optional<CappedPurchaseCardMetric> find(String code) {
        CappedPurchaseCardMetric hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CappedPurchaseCardMetric found = inner.find(code).orElse(null);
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
    public void save(CappedPurchaseCardMetric item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CappedPurchaseCardMetric> list() {
        return inner.list();
    }
}
