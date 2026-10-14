package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedFundSnapshotStore implements FundSnapshotStore {
    private final FundSnapshotStore inner;
    private final TtlCache<FundSnapshot> cache;
    private int hits;
    private int misses;

    public CachedFundSnapshotStore(FundSnapshotStore inner, TtlCache<FundSnapshot> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public FundSnapshotStore getInner() {
        return inner;
    }

    public TtlCache<FundSnapshot> getCache() {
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
    public Optional<FundSnapshot> find(String code) {
        FundSnapshot hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            FundSnapshot found = inner.find(code).orElse(null);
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
    public void save(FundSnapshot item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<FundSnapshot> list() {
        return inner.list();
    }
}
