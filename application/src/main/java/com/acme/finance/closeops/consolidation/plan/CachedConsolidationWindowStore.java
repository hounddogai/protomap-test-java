package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedConsolidationWindowStore implements ConsolidationWindowStore {
    private final ConsolidationWindowStore inner;
    private final TtlCache<ConsolidationWindow> cache;
    private int hits;
    private int misses;

    public CachedConsolidationWindowStore(
            ConsolidationWindowStore inner,
            TtlCache<ConsolidationWindow> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ConsolidationWindowStore getInner() {
        return inner;
    }

    public TtlCache<ConsolidationWindow> getCache() {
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
    public Optional<ConsolidationWindow> find(String code) {
        ConsolidationWindow hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ConsolidationWindow found = inner.find(code).orElse(null);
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
    public void save(ConsolidationWindow item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ConsolidationWindow> list() {
        return inner.list();
    }
}
