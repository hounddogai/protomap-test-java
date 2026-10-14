package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLenientRightOfUseTierStore implements LenientRightOfUseTierStore {
    private final LenientRightOfUseTierStore inner;
    private final TtlCache<LenientRightOfUseTier> cache;
    private int hits;
    private int misses;

    public CachedLenientRightOfUseTierStore(
            LenientRightOfUseTierStore inner,
            TtlCache<LenientRightOfUseTier> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LenientRightOfUseTierStore getInner() {
        return inner;
    }

    public TtlCache<LenientRightOfUseTier> getCache() {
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
    public Optional<LenientRightOfUseTier> find(String code) {
        LenientRightOfUseTier hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LenientRightOfUseTier found = inner.find(code).orElse(null);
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
    public void save(LenientRightOfUseTier item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LenientRightOfUseTier> list() {
        return inner.list();
    }
}
