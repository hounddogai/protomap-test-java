package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScheduledPeriodCloseClaimStore implements ScheduledPeriodCloseClaimStore {
    private final ScheduledPeriodCloseClaimStore inner;
    private final TtlCache<ScheduledPeriodCloseClaim> cache;
    private int hits;
    private int misses;

    public CachedScheduledPeriodCloseClaimStore(
            ScheduledPeriodCloseClaimStore inner,
            TtlCache<ScheduledPeriodCloseClaim> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScheduledPeriodCloseClaimStore getInner() {
        return inner;
    }

    public TtlCache<ScheduledPeriodCloseClaim> getCache() {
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
    public Optional<ScheduledPeriodCloseClaim> find(String code) {
        ScheduledPeriodCloseClaim hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScheduledPeriodCloseClaim found = inner.find(code).orElse(null);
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
    public void save(ScheduledPeriodCloseClaim item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScheduledPeriodCloseClaim> list() {
        return inner.list();
    }
}
