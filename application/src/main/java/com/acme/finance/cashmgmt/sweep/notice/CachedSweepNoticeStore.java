package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedSweepNoticeStore implements SweepNoticeStore {
    private final SweepNoticeStore inner;
    private final TtlCache<SweepNotice> cache;
    private int hits;
    private int misses;

    public CachedSweepNoticeStore(SweepNoticeStore inner, TtlCache<SweepNotice> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public SweepNoticeStore getInner() {
        return inner;
    }

    public TtlCache<SweepNotice> getCache() {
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
    public Optional<SweepNotice> find(String code) {
        SweepNotice hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            SweepNotice found = inner.find(code).orElse(null);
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
    public void save(SweepNotice item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<SweepNotice> list() {
        return inner.list();
    }
}
