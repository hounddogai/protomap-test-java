package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAdaptiveAttestationGroupStore implements AdaptiveAttestationGroupStore {
    private final AdaptiveAttestationGroupStore inner;
    private final TtlCache<AdaptiveAttestationGroup> cache;
    private int hits;
    private int misses;

    public CachedAdaptiveAttestationGroupStore(
            AdaptiveAttestationGroupStore inner,
            TtlCache<AdaptiveAttestationGroup> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AdaptiveAttestationGroupStore getInner() {
        return inner;
    }

    public TtlCache<AdaptiveAttestationGroup> getCache() {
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
    public Optional<AdaptiveAttestationGroup> find(String code) {
        AdaptiveAttestationGroup hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AdaptiveAttestationGroup found = inner.find(code).orElse(null);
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
    public void save(AdaptiveAttestationGroup item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AdaptiveAttestationGroup> list() {
        return inner.list();
    }
}
