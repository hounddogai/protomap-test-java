package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedNexusBundleStore implements NexusBundleStore {
    private final NexusBundleStore inner;
    private final TtlCache<NexusBundle> cache;
    private int hits;
    private int misses;

    public CachedNexusBundleStore(NexusBundleStore inner, TtlCache<NexusBundle> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public NexusBundleStore getInner() {
        return inner;
    }

    public TtlCache<NexusBundle> getCache() {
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
    public Optional<NexusBundle> find(String code) {
        NexusBundle hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            NexusBundle found = inner.find(code).orElse(null);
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
    public void save(NexusBundle item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<NexusBundle> list() {
        return inner.list();
    }
}
