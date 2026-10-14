package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRightOfUseScheduleStore implements RightOfUseScheduleStore {
    private final RightOfUseScheduleStore inner;
    private final TtlCache<RightOfUseSchedule> cache;
    private int hits;
    private int misses;

    public CachedRightOfUseScheduleStore(
            RightOfUseScheduleStore inner,
            TtlCache<RightOfUseSchedule> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RightOfUseScheduleStore getInner() {
        return inner;
    }

    public TtlCache<RightOfUseSchedule> getCache() {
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
    public Optional<RightOfUseSchedule> find(String code) {
        RightOfUseSchedule hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RightOfUseSchedule found = inner.find(code).orElse(null);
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
    public void save(RightOfUseSchedule item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RightOfUseSchedule> list() {
        return inner.list();
    }
}
