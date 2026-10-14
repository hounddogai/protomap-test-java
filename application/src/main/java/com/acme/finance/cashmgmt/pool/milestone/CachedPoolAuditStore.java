package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPoolAuditStore implements PoolAuditStore {
    private final PoolAuditStore inner;
    private final TtlCache<PoolAudit> cache;
    private int hits;
    private int misses;

    public CachedPoolAuditStore(PoolAuditStore inner, TtlCache<PoolAudit> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PoolAuditStore getInner() {
        return inner;
    }

    public TtlCache<PoolAudit> getCache() {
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
    public Optional<PoolAudit> find(String code) {
        PoolAudit hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PoolAudit found = inner.find(code).orElse(null);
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
    public void save(PoolAudit item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PoolAudit> list() {
        return inner.list();
    }
}
