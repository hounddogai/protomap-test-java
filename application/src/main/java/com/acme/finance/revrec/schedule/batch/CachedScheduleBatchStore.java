package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScheduleBatchStore implements ScheduleBatchStore {
    private final ScheduleBatchStore inner;
    private final TtlCache<ScheduleBatch> cache;
    private int hits;
    private int misses;

    public CachedScheduleBatchStore(ScheduleBatchStore inner, TtlCache<ScheduleBatch> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScheduleBatchStore getInner() {
        return inner;
    }

    public TtlCache<ScheduleBatch> getCache() {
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
    public Optional<ScheduleBatch> find(String code) {
        ScheduleBatch hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScheduleBatch found = inner.find(code).orElse(null);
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
    public void save(ScheduleBatch item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScheduleBatch> list() {
        return inner.list();
    }
}
