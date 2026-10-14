package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPrimaryBillingDraftStore implements PrimaryBillingDraftStore {
    private final PrimaryBillingDraftStore inner;
    private final TtlCache<PrimaryBillingDraft> cache;
    private int hits;
    private int misses;

    public CachedPrimaryBillingDraftStore(
            PrimaryBillingDraftStore inner,
            TtlCache<PrimaryBillingDraft> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PrimaryBillingDraftStore getInner() {
        return inner;
    }

    public TtlCache<PrimaryBillingDraft> getCache() {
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
    public Optional<PrimaryBillingDraft> find(String code) {
        PrimaryBillingDraft hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PrimaryBillingDraft found = inner.find(code).orElse(null);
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
    public void save(PrimaryBillingDraft item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PrimaryBillingDraft> list() {
        return inner.list();
    }
}
