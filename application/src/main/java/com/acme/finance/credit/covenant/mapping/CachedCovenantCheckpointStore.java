package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCovenantCheckpointStore implements CovenantCheckpointStore {
    private final CovenantCheckpointStore inner;
    private final TtlCache<CovenantCheckpoint> cache;
    private int hits;
    private int misses;

    public CachedCovenantCheckpointStore(
            CovenantCheckpointStore inner,
            TtlCache<CovenantCheckpoint> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CovenantCheckpointStore getInner() {
        return inner;
    }

    public TtlCache<CovenantCheckpoint> getCache() {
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
    public Optional<CovenantCheckpoint> find(String code) {
        CovenantCheckpoint hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CovenantCheckpoint found = inner.find(code).orElse(null);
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
    public void save(CovenantCheckpoint item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CovenantCheckpoint> list() {
        return inner.list();
    }
}
