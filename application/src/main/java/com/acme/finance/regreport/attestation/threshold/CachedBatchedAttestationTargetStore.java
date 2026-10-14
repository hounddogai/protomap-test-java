package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedBatchedAttestationTargetStore implements BatchedAttestationTargetStore {
    private final BatchedAttestationTargetStore inner;
    private final TtlCache<BatchedAttestationTarget> cache;
    private int hits;
    private int misses;

    public CachedBatchedAttestationTargetStore(
            BatchedAttestationTargetStore inner,
            TtlCache<BatchedAttestationTarget> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public BatchedAttestationTargetStore getInner() {
        return inner;
    }

    public TtlCache<BatchedAttestationTarget> getCache() {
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
    public Optional<BatchedAttestationTarget> find(String code) {
        BatchedAttestationTarget hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            BatchedAttestationTarget found = inner.find(code).orElse(null);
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
    public void save(BatchedAttestationTarget item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<BatchedAttestationTarget> list() {
        return inner.list();
    }
}
