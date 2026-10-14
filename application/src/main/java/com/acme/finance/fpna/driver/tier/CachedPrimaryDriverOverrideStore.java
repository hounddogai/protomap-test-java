package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPrimaryDriverOverrideStore implements PrimaryDriverOverrideStore {
    private final PrimaryDriverOverrideStore inner;
    private final TtlCache<PrimaryDriverOverride> cache;
    private int hits;
    private int misses;

    public CachedPrimaryDriverOverrideStore(
            PrimaryDriverOverrideStore inner,
            TtlCache<PrimaryDriverOverride> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PrimaryDriverOverrideStore getInner() {
        return inner;
    }

    public TtlCache<PrimaryDriverOverride> getCache() {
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
    public Optional<PrimaryDriverOverride> find(String code) {
        PrimaryDriverOverride hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PrimaryDriverOverride found = inner.find(code).orElse(null);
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
    public void save(PrimaryDriverOverride item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PrimaryDriverOverride> list() {
        return inner.list();
    }
}
