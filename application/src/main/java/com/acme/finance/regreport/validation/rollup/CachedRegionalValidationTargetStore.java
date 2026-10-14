package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRegionalValidationTargetStore implements RegionalValidationTargetStore {
    private final RegionalValidationTargetStore inner;
    private final TtlCache<RegionalValidationTarget> cache;
    private int hits;
    private int misses;

    public CachedRegionalValidationTargetStore(
            RegionalValidationTargetStore inner,
            TtlCache<RegionalValidationTarget> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RegionalValidationTargetStore getInner() {
        return inner;
    }

    public TtlCache<RegionalValidationTarget> getCache() {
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
    public Optional<RegionalValidationTarget> find(String code) {
        RegionalValidationTarget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RegionalValidationTarget found = inner.find(code).orElse(null);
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
    public void save(RegionalValidationTarget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RegionalValidationTarget> list() {
        return inner.list();
    }
}
