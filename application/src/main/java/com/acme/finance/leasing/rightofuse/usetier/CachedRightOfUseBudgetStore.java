package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRightOfUseBudgetStore implements RightOfUseBudgetStore {
    private final RightOfUseBudgetStore inner;
    private final TtlCache<RightOfUseBudget> cache;
    private int hits;
    private int misses;

    public CachedRightOfUseBudgetStore(
            RightOfUseBudgetStore inner,
            TtlCache<RightOfUseBudget> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RightOfUseBudgetStore getInner() {
        return inner;
    }

    public TtlCache<RightOfUseBudget> getCache() {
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
    public Optional<RightOfUseBudget> find(String code) {
        RightOfUseBudget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RightOfUseBudget found = inner.find(code).orElse(null);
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
    public void save(RightOfUseBudget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RightOfUseBudget> list() {
        return inner.list();
    }
}
