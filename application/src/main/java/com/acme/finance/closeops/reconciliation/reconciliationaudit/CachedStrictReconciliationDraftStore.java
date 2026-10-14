package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedStrictReconciliationDraftStore implements StrictReconciliationDraftStore {
    private final StrictReconciliationDraftStore inner;
    private final TtlCache<StrictReconciliationDraft> cache;
    private int hits;
    private int misses;

    public CachedStrictReconciliationDraftStore(
            StrictReconciliationDraftStore inner,
            TtlCache<StrictReconciliationDraft> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public StrictReconciliationDraftStore getInner() {
        return inner;
    }

    public TtlCache<StrictReconciliationDraft> getCache() {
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
    public Optional<StrictReconciliationDraft> find(String code) {
        StrictReconciliationDraft hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            StrictReconciliationDraft found = inner.find(code).orElse(null);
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
    public void save(StrictReconciliationDraft item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<StrictReconciliationDraft> list() {
        return inner.list();
    }
}
