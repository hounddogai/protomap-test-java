package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedCovenantTemplateStore implements CovenantTemplateStore {
    private final CovenantTemplateStore inner;
    private final TtlCache<CovenantTemplate> cache;
    private int hits;
    private int misses;

    public CachedCovenantTemplateStore(
            CovenantTemplateStore inner,
            TtlCache<CovenantTemplate> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public CovenantTemplateStore getInner() {
        return inner;
    }

    public TtlCache<CovenantTemplate> getCache() {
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
    public Optional<CovenantTemplate> find(String code) {
        CovenantTemplate hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            CovenantTemplate found = inner.find(code).orElse(null);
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
    public void save(CovenantTemplate item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<CovenantTemplate> list() {
        return inner.list();
    }
}
