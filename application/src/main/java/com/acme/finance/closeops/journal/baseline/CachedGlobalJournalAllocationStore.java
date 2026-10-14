package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedGlobalJournalAllocationStore implements GlobalJournalAllocationStore {
    private final GlobalJournalAllocationStore inner;
    private final TtlCache<GlobalJournalAllocation> cache;
    private int hits;
    private int misses;

    public CachedGlobalJournalAllocationStore(
            GlobalJournalAllocationStore inner,
            TtlCache<GlobalJournalAllocation> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public GlobalJournalAllocationStore getInner() {
        return inner;
    }

    public TtlCache<GlobalJournalAllocation> getCache() {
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
    public Optional<GlobalJournalAllocation> find(String code) {
        GlobalJournalAllocation hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            GlobalJournalAllocation found = inner.find(code).orElse(null);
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
    public void save(GlobalJournalAllocation item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<GlobalJournalAllocation> list() {
        return inner.list();
    }
}
