package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedReconciliationBundleStore implements ReconciliationBundleStore {
    private final ReconciliationBundleStore inner;
    private final TtlCache<ReconciliationBundle> cache;
    private int hits;
    private int misses;

    public CachedReconciliationBundleStore(
            ReconciliationBundleStore inner,
            TtlCache<ReconciliationBundle> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ReconciliationBundleStore getInner() {
        return inner;
    }

    public TtlCache<ReconciliationBundle> getCache() {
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
    public Optional<ReconciliationBundle> find(String code) {
        ReconciliationBundle hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ReconciliationBundle found = inner.find(code).orElse(null);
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
    public void save(ReconciliationBundle item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ReconciliationBundle> list() {
        return inner.list();
    }
}
