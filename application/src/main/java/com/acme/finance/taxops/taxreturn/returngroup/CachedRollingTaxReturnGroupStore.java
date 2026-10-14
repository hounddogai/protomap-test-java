package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRollingTaxReturnGroupStore implements RollingTaxReturnGroupStore {
    private final RollingTaxReturnGroupStore inner;
    private final TtlCache<RollingTaxReturnGroup> cache;
    private int hits;
    private int misses;

    public CachedRollingTaxReturnGroupStore(
            RollingTaxReturnGroupStore inner,
            TtlCache<RollingTaxReturnGroup> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RollingTaxReturnGroupStore getInner() {
        return inner;
    }

    public TtlCache<RollingTaxReturnGroup> getCache() {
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
    public Optional<RollingTaxReturnGroup> find(String code) {
        RollingTaxReturnGroup hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RollingTaxReturnGroup found = inner.find(code).orElse(null);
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
    public void save(RollingTaxReturnGroup item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RollingTaxReturnGroup> list() {
        return inner.list();
    }
}
