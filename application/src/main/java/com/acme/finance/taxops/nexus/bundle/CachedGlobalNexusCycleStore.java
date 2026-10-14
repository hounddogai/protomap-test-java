package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedGlobalNexusCycleStore implements GlobalNexusCycleStore {
    private final GlobalNexusCycleStore inner;
    private final TtlCache<GlobalNexusCycle> cache;
    private int hits;
    private int misses;

    public CachedGlobalNexusCycleStore(
            GlobalNexusCycleStore inner,
            TtlCache<GlobalNexusCycle> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public GlobalNexusCycleStore getInner() {
        return inner;
    }

    public TtlCache<GlobalNexusCycle> getCache() {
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
    public Optional<GlobalNexusCycle> find(String code) {
        GlobalNexusCycle hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            GlobalNexusCycle found = inner.find(code).orElse(null);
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
    public void save(GlobalNexusCycle item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<GlobalNexusCycle> list() {
        return inner.list();
    }
}
