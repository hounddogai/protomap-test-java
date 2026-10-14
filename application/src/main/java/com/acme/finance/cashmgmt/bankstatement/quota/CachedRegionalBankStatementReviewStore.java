package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRegionalBankStatementReviewStore implements RegionalBankStatementReviewStore {
    private final RegionalBankStatementReviewStore inner;
    private final TtlCache<RegionalBankStatementReview> cache;
    private int hits;
    private int misses;

    public CachedRegionalBankStatementReviewStore(
            RegionalBankStatementReviewStore inner,
            TtlCache<RegionalBankStatementReview> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RegionalBankStatementReviewStore getInner() {
        return inner;
    }

    public TtlCache<RegionalBankStatementReview> getCache() {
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
    public Optional<RegionalBankStatementReview> find(String code) {
        RegionalBankStatementReview hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RegionalBankStatementReview found = inner.find(code).orElse(null);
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
    public void save(RegionalBankStatementReview item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RegionalBankStatementReview> list() {
        return inner.list();
    }
}
