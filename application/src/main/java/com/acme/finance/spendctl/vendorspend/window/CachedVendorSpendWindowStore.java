package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedVendorSpendWindowStore implements VendorSpendWindowStore {
    private final VendorSpendWindowStore inner;
    private final TtlCache<VendorSpendWindow> cache;
    private int hits;
    private int misses;

    public CachedVendorSpendWindowStore(
            VendorSpendWindowStore inner,
            TtlCache<VendorSpendWindow> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public VendorSpendWindowStore getInner() {
        return inner;
    }

    public TtlCache<VendorSpendWindow> getCache() {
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
    public Optional<VendorSpendWindow> find(String code) {
        VendorSpendWindow hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            VendorSpendWindow found = inner.find(code).orElse(null);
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
    public void save(VendorSpendWindow item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<VendorSpendWindow> list() {
        return inner.list();
    }
}
