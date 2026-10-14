package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCashPositionWindowStore implements CashPositionWindowStore {
    private final CashPositionWindowStore inner;
    private final TtlCache<CashPositionWindow> cache;
    private int hits;
    private int misses;

    public CachedCashPositionWindowStore(
            CashPositionWindowStore inner,
            TtlCache<CashPositionWindow> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CashPositionWindowStore getInner() {
        return inner;
    }

    public TtlCache<CashPositionWindow> getCache() {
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
    public Optional<CashPositionWindow> find(String code) {
        CashPositionWindow hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CashPositionWindow found = inner.find(code).orElse(null);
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
    public void save(CashPositionWindow item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CashPositionWindow> list() {
        return inner.list();
    }
}
