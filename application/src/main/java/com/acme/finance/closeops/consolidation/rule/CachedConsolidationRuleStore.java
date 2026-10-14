package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedConsolidationRuleStore implements ConsolidationRuleStore {
    private final ConsolidationRuleStore inner;
    private final TtlCache<ConsolidationRule> cache;
    private int hits;
    private int misses;

    public CachedConsolidationRuleStore(
            ConsolidationRuleStore inner,
            TtlCache<ConsolidationRule> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ConsolidationRuleStore getInner() {
        return inner;
    }

    public TtlCache<ConsolidationRule> getCache() {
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
    public Optional<ConsolidationRule> find(String code) {
        ConsolidationRule hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ConsolidationRule found = inner.find(code).orElse(null);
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
    public void save(ConsolidationRule item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ConsolidationRule> list() {
        return inner.list();
    }
}
