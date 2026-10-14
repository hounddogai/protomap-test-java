package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedDefaultFilingThresholdStore implements DefaultFilingThresholdStore {
    private final DefaultFilingThresholdStore inner;
    private final TtlCache<DefaultFilingThreshold> cache;
    private int hits;
    private int misses;

    public CachedDefaultFilingThresholdStore(
            DefaultFilingThresholdStore inner,
            TtlCache<DefaultFilingThreshold> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public DefaultFilingThresholdStore getInner() {
        return inner;
    }

    public TtlCache<DefaultFilingThreshold> getCache() {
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
    public Optional<DefaultFilingThreshold> find(String code) {
        DefaultFilingThreshold hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            DefaultFilingThreshold found = inner.find(code).orElse(null);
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
    public void save(DefaultFilingThreshold item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<DefaultFilingThreshold> list() {
        return inner.list();
    }
}
