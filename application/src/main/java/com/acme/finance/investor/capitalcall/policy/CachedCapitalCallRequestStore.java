package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCapitalCallRequestStore implements CapitalCallRequestStore {
    private final CapitalCallRequestStore inner;
    private final TtlCache<CapitalCallRequest> cache;
    private int hits;
    private int misses;

    public CachedCapitalCallRequestStore(
            CapitalCallRequestStore inner,
            TtlCache<CapitalCallRequest> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CapitalCallRequestStore getInner() {
        return inner;
    }

    public TtlCache<CapitalCallRequest> getCache() {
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
    public Optional<CapitalCallRequest> find(String code) {
        CapitalCallRequest hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CapitalCallRequest found = inner.find(code).orElse(null);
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
    public void save(CapitalCallRequest item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CapitalCallRequest> list() {
        return inner.list();
    }
}
