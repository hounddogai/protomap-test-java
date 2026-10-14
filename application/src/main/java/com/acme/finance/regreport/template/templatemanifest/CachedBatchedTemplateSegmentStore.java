package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedBatchedTemplateSegmentStore implements BatchedTemplateSegmentStore {
    private final BatchedTemplateSegmentStore inner;
    private final TtlCache<BatchedTemplateSegment> cache;
    private int hits;
    private int misses;

    public CachedBatchedTemplateSegmentStore(
            BatchedTemplateSegmentStore inner,
            TtlCache<BatchedTemplateSegment> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public BatchedTemplateSegmentStore getInner() {
        return inner;
    }

    public TtlCache<BatchedTemplateSegment> getCache() {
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
    public Optional<BatchedTemplateSegment> find(String code) {
        BatchedTemplateSegment hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            BatchedTemplateSegment found = inner.find(code).orElse(null);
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
    public void save(BatchedTemplateSegment item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<BatchedTemplateSegment> list() {
        return inner.list();
    }
}
