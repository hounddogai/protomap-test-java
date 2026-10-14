package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedJournalQuotaStore implements JournalQuotaStore {
    private final JournalQuotaStore inner;
    private final TtlCache<JournalQuota> cache;
    private int hits;
    private int misses;

    public CachedJournalQuotaStore(JournalQuotaStore inner, TtlCache<JournalQuota> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public JournalQuotaStore getInner() {
        return inner;
    }

    public TtlCache<JournalQuota> getCache() {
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
    public Optional<JournalQuota> find(String code) {
        JournalQuota hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            JournalQuota found = inner.find(code).orElse(null);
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
    public void save(JournalQuota item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<JournalQuota> list() {
        return inner.list();
    }
}
