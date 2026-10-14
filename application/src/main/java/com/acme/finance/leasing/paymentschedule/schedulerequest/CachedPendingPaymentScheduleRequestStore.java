package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPendingPaymentScheduleRequestStore implements PendingPaymentScheduleRequestStore {
    private final PendingPaymentScheduleRequestStore inner;
    private final TtlCache<PendingPaymentScheduleRequest> cache;
    private int hits;
    private int misses;

    public CachedPendingPaymentScheduleRequestStore(
            PendingPaymentScheduleRequestStore inner,
            TtlCache<PendingPaymentScheduleRequest> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PendingPaymentScheduleRequestStore getInner() {
        return inner;
    }

    public TtlCache<PendingPaymentScheduleRequest> getCache() {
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
    public Optional<PendingPaymentScheduleRequest> find(String code) {
        PendingPaymentScheduleRequest hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PendingPaymentScheduleRequest found = inner.find(code).orElse(null);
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
    public void save(PendingPaymentScheduleRequest item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PendingPaymentScheduleRequest> list() {
        return inner.list();
    }
}
