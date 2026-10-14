package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLenientJournalTierStore implements LenientJournalTierStore {
    private final LenientJournalTierStore inner;
    private final TtlCache<LenientJournalTier> cache;
    private int hits;
    private int misses;

    public CachedLenientJournalTierStore(
            LenientJournalTierStore inner,
            TtlCache<LenientJournalTier> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LenientJournalTierStore getInner() {
        return inner;
    }

    public TtlCache<LenientJournalTier> getCache() {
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
    public Optional<LenientJournalTier> find(String code) {
        LenientJournalTier hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LenientJournalTier found = inner.find(code).orElse(null);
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
    public void save(LenientJournalTier item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LenientJournalTier> list() {
        return inner.list();
    }
}
