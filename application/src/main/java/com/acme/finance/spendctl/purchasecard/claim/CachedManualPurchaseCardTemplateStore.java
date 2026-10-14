package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedManualPurchaseCardTemplateStore implements ManualPurchaseCardTemplateStore {
    private final ManualPurchaseCardTemplateStore inner;
    private final TtlCache<ManualPurchaseCardTemplate> cache;
    private int hits;
    private int misses;

    public CachedManualPurchaseCardTemplateStore(
            ManualPurchaseCardTemplateStore inner,
            TtlCache<ManualPurchaseCardTemplate> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ManualPurchaseCardTemplateStore getInner() {
        return inner;
    }

    public TtlCache<ManualPurchaseCardTemplate> getCache() {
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
    public Optional<ManualPurchaseCardTemplate> find(String code) {
        ManualPurchaseCardTemplate hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ManualPurchaseCardTemplate found = inner.find(code).orElse(null);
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
    public void save(ManualPurchaseCardTemplate item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ManualPurchaseCardTemplate> list() {
        return inner.list();
    }
}
