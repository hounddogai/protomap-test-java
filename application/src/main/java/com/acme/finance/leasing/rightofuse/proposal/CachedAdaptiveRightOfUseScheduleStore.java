package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAdaptiveRightOfUseScheduleStore implements AdaptiveRightOfUseScheduleStore {
    private final AdaptiveRightOfUseScheduleStore inner;
    private final TtlCache<AdaptiveRightOfUseSchedule> cache;
    private int hits;
    private int misses;

    public CachedAdaptiveRightOfUseScheduleStore(
            AdaptiveRightOfUseScheduleStore inner,
            TtlCache<AdaptiveRightOfUseSchedule> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AdaptiveRightOfUseScheduleStore getInner() {
        return inner;
    }

    public TtlCache<AdaptiveRightOfUseSchedule> getCache() {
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
    public Optional<AdaptiveRightOfUseSchedule> find(String code) {
        AdaptiveRightOfUseSchedule hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AdaptiveRightOfUseSchedule found = inner.find(code).orElse(null);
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
    public void save(AdaptiveRightOfUseSchedule item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AdaptiveRightOfUseSchedule> list() {
        return inner.list();
    }
}
