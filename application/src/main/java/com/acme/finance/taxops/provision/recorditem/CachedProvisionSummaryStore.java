package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedProvisionSummaryStore implements ProvisionSummaryStore {
    private final ProvisionSummaryStore inner;
    private final TtlCache<ProvisionSummary> cache;
    private int hits;
    private int misses;

    public CachedProvisionSummaryStore(
            ProvisionSummaryStore inner,
            TtlCache<ProvisionSummary> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ProvisionSummaryStore getInner() {
        return inner;
    }

    public TtlCache<ProvisionSummary> getCache() {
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
    public Optional<ProvisionSummary> find(String code) {
        ProvisionSummary hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ProvisionSummary found = inner.find(code).orElse(null);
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
    public void save(ProvisionSummary item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ProvisionSummary> list() {
        return inner.list();
    }
}
