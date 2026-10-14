package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPendingDriverRuleStore implements PendingDriverRuleStore {
    private final PendingDriverRuleStore inner;
    private final TtlCache<PendingDriverRule> cache;
    private int hits;
    private int misses;

    public CachedPendingDriverRuleStore(
            PendingDriverRuleStore inner,
            TtlCache<PendingDriverRule> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PendingDriverRuleStore getInner() {
        return inner;
    }

    public TtlCache<PendingDriverRule> getCache() {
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
    public Optional<PendingDriverRule> find(String code) {
        PendingDriverRule hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PendingDriverRule found = inner.find(code).orElse(null);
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
    public void save(PendingDriverRule item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PendingDriverRule> list() {
        return inner.list();
    }
}
