package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedDeferralWindowStore implements DeferralWindowStore {
    private final DeferralWindowStore inner;
    private final TtlCache<DeferralWindow> cache;
    private int hits;
    private int misses;

    public CachedDeferralWindowStore(DeferralWindowStore inner, TtlCache<DeferralWindow> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public DeferralWindowStore getInner() {
        return inner;
    }

    public TtlCache<DeferralWindow> getCache() {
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
    public Optional<DeferralWindow> find(String code) {
        DeferralWindow hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            DeferralWindow found = inner.find(code).orElse(null);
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
    public void save(DeferralWindow item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<DeferralWindow> list() {
        return inner.list();
    }
}
