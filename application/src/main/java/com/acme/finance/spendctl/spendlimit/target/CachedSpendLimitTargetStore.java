package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedSpendLimitTargetStore implements SpendLimitTargetStore {
    private final SpendLimitTargetStore inner;
    private final TtlCache<SpendLimitTarget> cache;
    private int hits;
    private int misses;

    public CachedSpendLimitTargetStore(
            SpendLimitTargetStore inner,
            TtlCache<SpendLimitTarget> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public SpendLimitTargetStore getInner() {
        return inner;
    }

    public TtlCache<SpendLimitTarget> getCache() {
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
    public Optional<SpendLimitTarget> find(String code) {
        SpendLimitTarget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            SpendLimitTarget found = inner.find(code).orElse(null);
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
    public void save(SpendLimitTarget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<SpendLimitTarget> list() {
        return inner.list();
    }
}
