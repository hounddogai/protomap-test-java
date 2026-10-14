package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedEliminationAgreementStore implements EliminationAgreementStore {
    private final EliminationAgreementStore inner;
    private final TtlCache<EliminationAgreement> cache;
    private int hits;
    private int misses;

    public CachedEliminationAgreementStore(
            EliminationAgreementStore inner,
            TtlCache<EliminationAgreement> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public EliminationAgreementStore getInner() {
        return inner;
    }

    public TtlCache<EliminationAgreement> getCache() {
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
    public Optional<EliminationAgreement> find(String code) {
        EliminationAgreement hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            EliminationAgreement found = inner.find(code).orElse(null);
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
    public void save(EliminationAgreement item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<EliminationAgreement> list() {
        return inner.list();
    }
}
