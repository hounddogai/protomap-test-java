package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedBillingOverrideStore implements BillingOverrideStore {
    private final BillingOverrideStore inner;
    private final TtlCache<BillingOverride> cache;
    private int hits;
    private int misses;

    public CachedBillingOverrideStore(
            BillingOverrideStore inner,
            TtlCache<BillingOverride> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public BillingOverrideStore getInner() {
        return inner;
    }

    public TtlCache<BillingOverride> getCache() {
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
    public Optional<BillingOverride> find(String code) {
        BillingOverride hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            BillingOverride found = inner.find(code).orElse(null);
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
    public void save(BillingOverride item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<BillingOverride> list() {
        return inner.list();
    }
}
