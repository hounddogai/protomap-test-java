package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedValidationRequestStore implements ValidationRequestStore {
    private final ValidationRequestStore inner;
    private final TtlCache<ValidationRequest> cache;
    private int hits;
    private int misses;

    public CachedValidationRequestStore(
            ValidationRequestStore inner,
            TtlCache<ValidationRequest> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ValidationRequestStore getInner() {
        return inner;
    }

    public TtlCache<ValidationRequest> getCache() {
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
    public Optional<ValidationRequest> find(String code) {
        ValidationRequest hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ValidationRequest found = inner.find(code).orElse(null);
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
    public void save(ValidationRequest item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ValidationRequest> list() {
        return inner.list();
    }
}
