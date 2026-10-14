package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedWithholdingRequestStore implements WithholdingRequestStore {
    private final WithholdingRequestStore inner;
    private final TtlCache<WithholdingRequest> cache;
    private int hits;
    private int misses;

    public CachedWithholdingRequestStore(
            WithholdingRequestStore inner,
            TtlCache<WithholdingRequest> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public WithholdingRequestStore getInner() {
        return inner;
    }

    public TtlCache<WithholdingRequest> getCache() {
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
    public Optional<WithholdingRequest> find(String code) {
        WithholdingRequest hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            WithholdingRequest found = inner.find(code).orElse(null);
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
    public void save(WithholdingRequest item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<WithholdingRequest> list() {
        return inner.list();
    }
}
