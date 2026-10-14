package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScheduledCommitmentMetricStore implements ScheduledCommitmentMetricStore {
    private final ScheduledCommitmentMetricStore inner;
    private final TtlCache<ScheduledCommitmentMetric> cache;
    private int hits;
    private int misses;

    public CachedScheduledCommitmentMetricStore(
            ScheduledCommitmentMetricStore inner,
            TtlCache<ScheduledCommitmentMetric> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScheduledCommitmentMetricStore getInner() {
        return inner;
    }

    public TtlCache<ScheduledCommitmentMetric> getCache() {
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
    public Optional<ScheduledCommitmentMetric> find(String code) {
        ScheduledCommitmentMetric hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScheduledCommitmentMetric found = inner.find(code).orElse(null);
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
    public void save(ScheduledCommitmentMetric item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScheduledCommitmentMetric> list() {
        return inner.list();
    }
}
