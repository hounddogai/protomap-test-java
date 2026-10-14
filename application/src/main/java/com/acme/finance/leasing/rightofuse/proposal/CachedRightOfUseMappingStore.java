package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRightOfUseMappingStore implements RightOfUseMappingStore {
    private final RightOfUseMappingStore inner;
    private final TtlCache<RightOfUseMapping> cache;
    private int hits;
    private int misses;

    public CachedRightOfUseMappingStore(
            RightOfUseMappingStore inner,
            TtlCache<RightOfUseMapping> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RightOfUseMappingStore getInner() {
        return inner;
    }

    public TtlCache<RightOfUseMapping> getCache() {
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
    public Optional<RightOfUseMapping> find(String code) {
        RightOfUseMapping hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RightOfUseMapping found = inner.find(code).orElse(null);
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
    public void save(RightOfUseMapping item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RightOfUseMapping> list() {
        return inner.list();
    }
}
