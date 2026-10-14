package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedRollingJournalAgreementStore implements RollingJournalAgreementStore {
    private final RollingJournalAgreementStore inner;
    private final TtlCache<RollingJournalAgreement> cache;
    private int hits;
    private int misses;

    public CachedRollingJournalAgreementStore(
            RollingJournalAgreementStore inner,
            TtlCache<RollingJournalAgreement> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public RollingJournalAgreementStore getInner() {
        return inner;
    }

    public TtlCache<RollingJournalAgreement> getCache() {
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
    public Optional<RollingJournalAgreement> find(String code) {
        RollingJournalAgreement hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            RollingJournalAgreement found = inner.find(code).orElse(null);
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
    public void save(RollingJournalAgreement item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<RollingJournalAgreement> list() {
        return inner.list();
    }
}
