package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedFilingRecordStore implements FilingRecordStore {
    private final FilingRecordStore inner;
    private final TtlCache<FilingRecord> cache;
    private int hits;
    private int misses;

    public CachedFilingRecordStore(FilingRecordStore inner, TtlCache<FilingRecord> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public FilingRecordStore getInner() {
        return inner;
    }

    public TtlCache<FilingRecord> getCache() {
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
    public Optional<FilingRecord> find(String code) {
        FilingRecord hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            FilingRecord found = inner.find(code).orElse(null);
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
    public void save(FilingRecord item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<FilingRecord> list() {
        return inner.list();
    }
}
