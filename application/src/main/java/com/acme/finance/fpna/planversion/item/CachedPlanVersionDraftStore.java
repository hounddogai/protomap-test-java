package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedPlanVersionDraftStore implements PlanVersionDraftStore {
    private final PlanVersionDraftStore inner;
    private final TtlCache<PlanVersionDraft> cache;
    private int hits;
    private int misses;

    public CachedPlanVersionDraftStore(
            PlanVersionDraftStore inner,
            TtlCache<PlanVersionDraft> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public PlanVersionDraftStore getInner() {
        return inner;
    }

    public TtlCache<PlanVersionDraft> getCache() {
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
    public Optional<PlanVersionDraft> find(String code) {
        PlanVersionDraft hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            PlanVersionDraft found = inner.find(code).orElse(null);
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
    public void save(PlanVersionDraft item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<PlanVersionDraft> list() {
        return inner.list();
    }
}
