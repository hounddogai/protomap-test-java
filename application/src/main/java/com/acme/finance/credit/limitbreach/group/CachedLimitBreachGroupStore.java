package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLimitBreachGroupStore implements LimitBreachGroupStore {
    private final LimitBreachGroupStore inner;
    private final TtlCache<LimitBreachGroup> cache;
    private int hits;
    private int misses;

    public CachedLimitBreachGroupStore(
            LimitBreachGroupStore inner,
            TtlCache<LimitBreachGroup> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LimitBreachGroupStore getInner() {
        return inner;
    }

    public TtlCache<LimitBreachGroup> getCache() {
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
    public Optional<LimitBreachGroup> find(String code) {
        LimitBreachGroup hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LimitBreachGroup found = inner.find(code).orElse(null);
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
    public void save(LimitBreachGroup item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LimitBreachGroup> list() {
        return inner.list();
    }
}
