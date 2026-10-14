package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedFilingClaimStore implements FilingClaimStore {
    private final FilingClaimStore inner;
    private final TtlCache<FilingClaim> cache;
    private int hits;
    private int misses;

    public CachedFilingClaimStore(FilingClaimStore inner, TtlCache<FilingClaim> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public FilingClaimStore getInner() {
        return inner;
    }

    public TtlCache<FilingClaim> getCache() {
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
    public Optional<FilingClaim> find(String code) {
        FilingClaim hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            FilingClaim found = inner.find(code).orElse(null);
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
    public void save(FilingClaim item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<FilingClaim> list() {
        return inner.list();
    }
}
