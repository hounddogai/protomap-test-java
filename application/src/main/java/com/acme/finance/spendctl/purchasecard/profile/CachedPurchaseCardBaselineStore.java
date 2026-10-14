package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPurchaseCardBaselineStore implements PurchaseCardBaselineStore {
    private final PurchaseCardBaselineStore inner;
    private final TtlCache<PurchaseCardBaseline> cache;
    private int hits;
    private int misses;

    public CachedPurchaseCardBaselineStore(
            PurchaseCardBaselineStore inner,
            TtlCache<PurchaseCardBaseline> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PurchaseCardBaselineStore getInner() {
        return inner;
    }

    public TtlCache<PurchaseCardBaseline> getCache() {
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
    public Optional<PurchaseCardBaseline> find(String code) {
        PurchaseCardBaseline hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PurchaseCardBaseline found = inner.find(code).orElse(null);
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
    public void save(PurchaseCardBaseline item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PurchaseCardBaseline> list() {
        return inner.list();
    }
}
