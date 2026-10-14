package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedVendorSpendReservationStore implements VendorSpendReservationStore {
    private final VendorSpendReservationStore inner;
    private final TtlCache<VendorSpendReservation> cache;
    private int hits;
    private int misses;

    public CachedVendorSpendReservationStore(
            VendorSpendReservationStore inner,
            TtlCache<VendorSpendReservation> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public VendorSpendReservationStore getInner() {
        return inner;
    }

    public TtlCache<VendorSpendReservation> getCache() {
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
    public Optional<VendorSpendReservation> find(String code) {
        VendorSpendReservation hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            VendorSpendReservation found = inner.find(code).orElse(null);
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
    public void save(VendorSpendReservation item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<VendorSpendReservation> list() {
        return inner.list();
    }
}
