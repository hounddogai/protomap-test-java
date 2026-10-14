package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAttestationTierStore implements AttestationTierStore {
    private final AttestationTierStore inner;
    private final TtlCache<AttestationTier> cache;
    private int hits;
    private int misses;

    public CachedAttestationTierStore(
            AttestationTierStore inner,
            TtlCache<AttestationTier> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AttestationTierStore getInner() {
        return inner;
    }

    public TtlCache<AttestationTier> getCache() {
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
    public Optional<AttestationTier> find(String code) {
        AttestationTier hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AttestationTier found = inner.find(code).orElse(null);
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
    public void save(AttestationTier item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AttestationTier> list() {
        return inner.list();
    }
}
