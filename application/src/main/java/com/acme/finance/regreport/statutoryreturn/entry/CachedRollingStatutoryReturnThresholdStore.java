package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRollingStatutoryReturnThresholdStore implements RollingStatutoryReturnThresholdStore {
    private final RollingStatutoryReturnThresholdStore inner;
    private final TtlCache<RollingStatutoryReturnThreshold> cache;
    private int hits;
    private int misses;

    public CachedRollingStatutoryReturnThresholdStore(
            RollingStatutoryReturnThresholdStore inner,
            TtlCache<RollingStatutoryReturnThreshold> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RollingStatutoryReturnThresholdStore getInner() {
        return inner;
    }

    public TtlCache<RollingStatutoryReturnThreshold> getCache() {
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
    public Optional<RollingStatutoryReturnThreshold> find(String code) {
        RollingStatutoryReturnThreshold hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RollingStatutoryReturnThreshold found = inner.find(code).orElse(null);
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
    public void save(RollingStatutoryReturnThreshold item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RollingStatutoryReturnThreshold> list() {
        return inner.list();
    }
}
