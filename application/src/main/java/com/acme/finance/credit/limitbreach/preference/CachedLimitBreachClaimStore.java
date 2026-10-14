package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLimitBreachClaimStore implements LimitBreachClaimStore {
    private final LimitBreachClaimStore inner;
    private final TtlCache<LimitBreachClaim> cache;
    private int hits;
    private int misses;

    public CachedLimitBreachClaimStore(
            LimitBreachClaimStore inner,
            TtlCache<LimitBreachClaim> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LimitBreachClaimStore getInner() {
        return inner;
    }

    public TtlCache<LimitBreachClaim> getCache() {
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
    public Optional<LimitBreachClaim> find(String code) {
        LimitBreachClaim hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LimitBreachClaim found = inner.find(code).orElse(null);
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
    public void save(LimitBreachClaim item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LimitBreachClaim> list() {
        return inner.list();
    }
}
