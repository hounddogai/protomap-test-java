package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedTemplateBatchStore implements TemplateBatchStore {
    private final TemplateBatchStore inner;
    private final TtlCache<TemplateBatch> cache;
    private int hits;
    private int misses;

    public CachedTemplateBatchStore(TemplateBatchStore inner, TtlCache<TemplateBatch> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public TemplateBatchStore getInner() {
        return inner;
    }

    public TtlCache<TemplateBatch> getCache() {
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
    public Optional<TemplateBatch> find(String code) {
        TemplateBatch hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            TemplateBatch found = inner.find(code).orElse(null);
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
    public void save(TemplateBatch item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<TemplateBatch> list() {
        return inner.list();
    }
}
