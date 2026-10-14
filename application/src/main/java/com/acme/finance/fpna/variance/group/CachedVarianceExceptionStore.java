package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedVarianceExceptionStore implements VarianceExceptionStore {
    private final VarianceExceptionStore inner;
    private final TtlCache<VarianceException> cache;
    private int hits;
    private int misses;

    public CachedVarianceExceptionStore(
            VarianceExceptionStore inner,
            TtlCache<VarianceException> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public VarianceExceptionStore getInner() {
        return inner;
    }

    public TtlCache<VarianceException> getCache() {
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
    public Optional<VarianceException> find(String code) {
        VarianceException hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            VarianceException found = inner.find(code).orElse(null);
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
    public void save(VarianceException item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<VarianceException> list() {
        return inner.list();
    }
}
