package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLimitBreachPolicyStore implements LimitBreachPolicyStore {
    private final LimitBreachPolicyStore inner;
    private final TtlCache<LimitBreachPolicy> cache;
    private int hits;
    private int misses;

    public CachedLimitBreachPolicyStore(
            LimitBreachPolicyStore inner,
            TtlCache<LimitBreachPolicy> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LimitBreachPolicyStore getInner() {
        return inner;
    }

    public TtlCache<LimitBreachPolicy> getCache() {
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
    public Optional<LimitBreachPolicy> find(String code) {
        LimitBreachPolicy hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LimitBreachPolicy found = inner.find(code).orElse(null);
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
    public void save(LimitBreachPolicy item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LimitBreachPolicy> list() {
        return inner.list();
    }
}
