package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRegionalAllocationMetricStore implements RegionalAllocationMetricStore {
    private final RegionalAllocationMetricStore inner;
    private final TtlCache<RegionalAllocationMetric> cache;
    private int hits;
    private int misses;

    public CachedRegionalAllocationMetricStore(
            RegionalAllocationMetricStore inner,
            TtlCache<RegionalAllocationMetric> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RegionalAllocationMetricStore getInner() {
        return inner;
    }

    public TtlCache<RegionalAllocationMetric> getCache() {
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
    public Optional<RegionalAllocationMetric> find(String code) {
        RegionalAllocationMetric hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RegionalAllocationMetric found = inner.find(code).orElse(null);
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
    public void save(RegionalAllocationMetric item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RegionalAllocationMetric> list() {
        return inner.list();
    }
}
