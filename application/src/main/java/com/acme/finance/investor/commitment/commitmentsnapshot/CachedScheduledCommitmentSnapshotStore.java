package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScheduledCommitmentSnapshotStore implements ScheduledCommitmentSnapshotStore {
    private final ScheduledCommitmentSnapshotStore inner;
    private final TtlCache<ScheduledCommitmentSnapshot> cache;
    private int hits;
    private int misses;

    public CachedScheduledCommitmentSnapshotStore(
            ScheduledCommitmentSnapshotStore inner,
            TtlCache<ScheduledCommitmentSnapshot> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScheduledCommitmentSnapshotStore getInner() {
        return inner;
    }

    public TtlCache<ScheduledCommitmentSnapshot> getCache() {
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
    public Optional<ScheduledCommitmentSnapshot> find(String code) {
        ScheduledCommitmentSnapshot hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScheduledCommitmentSnapshot found = inner.find(code).orElse(null);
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
    public void save(ScheduledCommitmentSnapshot item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScheduledCommitmentSnapshot> list() {
        return inner.list();
    }
}
