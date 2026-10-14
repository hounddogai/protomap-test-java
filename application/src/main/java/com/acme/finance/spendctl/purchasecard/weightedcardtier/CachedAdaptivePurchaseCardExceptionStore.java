package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAdaptivePurchaseCardExceptionStore implements AdaptivePurchaseCardExceptionStore {
    private final AdaptivePurchaseCardExceptionStore inner;
    private final TtlCache<AdaptivePurchaseCardException> cache;
    private int hits;
    private int misses;

    public CachedAdaptivePurchaseCardExceptionStore(
            AdaptivePurchaseCardExceptionStore inner,
            TtlCache<AdaptivePurchaseCardException> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AdaptivePurchaseCardExceptionStore getInner() {
        return inner;
    }

    public TtlCache<AdaptivePurchaseCardException> getCache() {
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
    public Optional<AdaptivePurchaseCardException> find(String code) {
        AdaptivePurchaseCardException hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AdaptivePurchaseCardException found = inner.find(code).orElse(null);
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
    public void save(AdaptivePurchaseCardException item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AdaptivePurchaseCardException> list() {
        return inner.list();
    }
}
