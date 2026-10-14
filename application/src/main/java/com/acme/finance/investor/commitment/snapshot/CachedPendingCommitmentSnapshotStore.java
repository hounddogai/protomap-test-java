package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPendingCommitmentSnapshotStore implements PendingCommitmentSnapshotStore {
    private final PendingCommitmentSnapshotStore inner;
    private final TtlCache<PendingCommitmentSnapshot> cache;
    private int hits;
    private int misses;

    public CachedPendingCommitmentSnapshotStore(
            PendingCommitmentSnapshotStore inner,
            TtlCache<PendingCommitmentSnapshot> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PendingCommitmentSnapshotStore getInner() {
        return inner;
    }

    public TtlCache<PendingCommitmentSnapshot> getCache() {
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
    public Optional<PendingCommitmentSnapshot> find(String code) {
        PendingCommitmentSnapshot hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PendingCommitmentSnapshot found = inner.find(code).orElse(null);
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
    public void save(PendingCommitmentSnapshot item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PendingCommitmentSnapshot> list() {
        return inner.list();
    }
}
