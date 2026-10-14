package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAdaptiveWithholdingManifestStore implements AdaptiveWithholdingManifestStore {
    private final AdaptiveWithholdingManifestStore inner;
    private final TtlCache<AdaptiveWithholdingManifest> cache;
    private int hits;
    private int misses;

    public CachedAdaptiveWithholdingManifestStore(
            AdaptiveWithholdingManifestStore inner,
            TtlCache<AdaptiveWithholdingManifest> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AdaptiveWithholdingManifestStore getInner() {
        return inner;
    }

    public TtlCache<AdaptiveWithholdingManifest> getCache() {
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
    public Optional<AdaptiveWithholdingManifest> find(String code) {
        AdaptiveWithholdingManifest hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AdaptiveWithholdingManifest found = inner.find(code).orElse(null);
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
    public void save(AdaptiveWithholdingManifest item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AdaptiveWithholdingManifest> list() {
        return inner.list();
    }
}
