package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedTemplateTierStore implements TemplateTierStore {
    private final TemplateTierStore inner;
    private final TtlCache<TemplateTier> cache;
    private int hits;
    private int misses;

    public CachedTemplateTierStore(TemplateTierStore inner, TtlCache<TemplateTier> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public TemplateTierStore getInner() {
        return inner;
    }

    public TtlCache<TemplateTier> getCache() {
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
    public Optional<TemplateTier> find(String code) {
        TemplateTier hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            TemplateTier found = inner.find(code).orElse(null);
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
    public void save(TemplateTier item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<TemplateTier> list() {
        return inner.list();
    }
}
