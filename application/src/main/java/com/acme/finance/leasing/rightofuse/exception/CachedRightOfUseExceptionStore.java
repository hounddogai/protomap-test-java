package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRightOfUseExceptionStore implements RightOfUseExceptionStore {
    private final RightOfUseExceptionStore inner;
    private final TtlCache<RightOfUseException> cache;
    private int hits;
    private int misses;

    public CachedRightOfUseExceptionStore(
            RightOfUseExceptionStore inner,
            TtlCache<RightOfUseException> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RightOfUseExceptionStore getInner() {
        return inner;
    }

    public TtlCache<RightOfUseException> getCache() {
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
    public Optional<RightOfUseException> find(String code) {
        RightOfUseException hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RightOfUseException found = inner.find(code).orElse(null);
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
    public void save(RightOfUseException item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RightOfUseException> list() {
        return inner.list();
    }
}
