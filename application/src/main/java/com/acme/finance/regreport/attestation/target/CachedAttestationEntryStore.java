package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAttestationEntryStore implements AttestationEntryStore {
    private final AttestationEntryStore inner;
    private final TtlCache<AttestationEntry> cache;
    private int hits;
    private int misses;

    public CachedAttestationEntryStore(
            AttestationEntryStore inner,
            TtlCache<AttestationEntry> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AttestationEntryStore getInner() {
        return inner;
    }

    public TtlCache<AttestationEntry> getCache() {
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
    public Optional<AttestationEntry> find(String code) {
        AttestationEntry hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AttestationEntry found = inner.find(code).orElse(null);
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
    public void save(AttestationEntry item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AttestationEntry> list() {
        return inner.list();
    }
}
