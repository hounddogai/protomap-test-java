package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedScenarioExceptionStore implements ScenarioExceptionStore {
    private final ScenarioExceptionStore inner;
    private final TtlCache<ScenarioException> cache;
    private int hits;
    private int misses;

    public CachedScenarioExceptionStore(
            ScenarioExceptionStore inner,
            TtlCache<ScenarioException> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ScenarioExceptionStore getInner() {
        return inner;
    }

    public TtlCache<ScenarioException> getCache() {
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
    public Optional<ScenarioException> find(String code) {
        ScenarioException hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ScenarioException found = inner.find(code).orElse(null);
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
    public void save(ScenarioException item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ScenarioException> list() {
        return inner.list();
    }
}
