package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAdaptiveAttestationPolicyStore implements AdaptiveAttestationPolicyStore {
    private final AdaptiveAttestationPolicyStore inner;
    private final TtlCache<AdaptiveAttestationPolicy> cache;
    private int hits;
    private int misses;

    public CachedAdaptiveAttestationPolicyStore(
            AdaptiveAttestationPolicyStore inner,
            TtlCache<AdaptiveAttestationPolicy> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AdaptiveAttestationPolicyStore getInner() {
        return inner;
    }

    public TtlCache<AdaptiveAttestationPolicy> getCache() {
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
    public Optional<AdaptiveAttestationPolicy> find(String code) {
        AdaptiveAttestationPolicy hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AdaptiveAttestationPolicy found = inner.find(code).orElse(null);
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
    public void save(AdaptiveAttestationPolicy item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AdaptiveAttestationPolicy> list() {
        return inner.list();
    }
}
