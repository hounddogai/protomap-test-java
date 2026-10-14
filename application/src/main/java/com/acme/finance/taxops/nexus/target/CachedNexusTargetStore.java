package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedNexusTargetStore implements NexusTargetStore {
    private final NexusTargetStore inner;
    private final TtlCache<NexusTarget> cache;
    private int hits;
    private int misses;

    public CachedNexusTargetStore(NexusTargetStore inner, TtlCache<NexusTarget> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public NexusTargetStore getInner() {
        return inner;
    }

    public TtlCache<NexusTarget> getCache() {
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
    public Optional<NexusTarget> find(String code) {
        NexusTarget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            NexusTarget found = inner.find(code).orElse(null);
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
    public void save(NexusTarget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<NexusTarget> list() {
        return inner.list();
    }
}
