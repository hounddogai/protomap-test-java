package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedManualAccrualWindowStore implements ManualAccrualWindowStore {
    private final ManualAccrualWindowStore inner;
    private final TtlCache<ManualAccrualWindow> cache;
    private int hits;
    private int misses;

    public CachedManualAccrualWindowStore(
            ManualAccrualWindowStore inner,
            TtlCache<ManualAccrualWindow> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ManualAccrualWindowStore getInner() {
        return inner;
    }

    public TtlCache<ManualAccrualWindow> getCache() {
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
    public Optional<ManualAccrualWindow> find(String code) {
        ManualAccrualWindow hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ManualAccrualWindow found = inner.find(code).orElse(null);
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
    public void save(ManualAccrualWindow item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ManualAccrualWindow> list() {
        return inner.list();
    }
}
