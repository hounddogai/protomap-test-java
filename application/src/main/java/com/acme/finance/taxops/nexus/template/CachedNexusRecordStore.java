package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedNexusRecordStore implements NexusRecordStore {
    private final NexusRecordStore inner;
    private final TtlCache<NexusRecord> cache;
    private int hits;
    private int misses;

    public CachedNexusRecordStore(NexusRecordStore inner, TtlCache<NexusRecord> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public NexusRecordStore getInner() {
        return inner;
    }

    public TtlCache<NexusRecord> getCache() {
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
    public Optional<NexusRecord> find(String code) {
        NexusRecord hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            NexusRecord found = inner.find(code).orElse(null);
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
    public void save(NexusRecord item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<NexusRecord> list() {
        return inner.list();
    }
}
