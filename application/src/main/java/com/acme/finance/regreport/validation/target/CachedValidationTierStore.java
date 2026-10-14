package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedValidationTierStore implements ValidationTierStore {
    private final ValidationTierStore inner;
    private final TtlCache<ValidationTier> cache;
    private int hits;
    private int misses;

    public CachedValidationTierStore(ValidationTierStore inner, TtlCache<ValidationTier> cache, int hits, int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ValidationTierStore getInner() {
        return inner;
    }

    public TtlCache<ValidationTier> getCache() {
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
    public Optional<ValidationTier> find(String code) {
        ValidationTier hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ValidationTier found = inner.find(code).orElse(null);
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
    public void save(ValidationTier item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ValidationTier> list() {
        return inner.list();
    }
}
