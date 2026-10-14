package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedNavCheckpointStore implements NavCheckpointStore {
    private final NavCheckpointStore inner;
    private final TtlCache<NavCheckpoint> cache;
    private int hits;
    private int misses;

    public CachedNavCheckpointStore(NavCheckpointStore inner, TtlCache<NavCheckpoint> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public NavCheckpointStore getInner() {
        return inner;
    }

    public TtlCache<NavCheckpoint> getCache() {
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
    public Optional<NavCheckpoint> find(String code) {
        NavCheckpoint hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            NavCheckpoint found = inner.find(code).orElse(null);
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
    public void save(NavCheckpoint item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<NavCheckpoint> list() {
        return inner.list();
    }
}
