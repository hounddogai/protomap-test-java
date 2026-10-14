package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRegionalBillingNoticeStore implements RegionalBillingNoticeStore {
    private final RegionalBillingNoticeStore inner;
    private final TtlCache<RegionalBillingNotice> cache;
    private int hits;
    private int misses;

    public CachedRegionalBillingNoticeStore(
            RegionalBillingNoticeStore inner,
            TtlCache<RegionalBillingNotice> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RegionalBillingNoticeStore getInner() {
        return inner;
    }

    public TtlCache<RegionalBillingNotice> getCache() {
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
    public Optional<RegionalBillingNotice> find(String code) {
        RegionalBillingNotice hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RegionalBillingNotice found = inner.find(code).orElse(null);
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
    public void save(RegionalBillingNotice item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RegionalBillingNotice> list() {
        return inner.list();
    }
}
