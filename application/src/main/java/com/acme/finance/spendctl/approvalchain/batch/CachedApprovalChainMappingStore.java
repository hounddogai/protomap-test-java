package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedApprovalChainMappingStore implements ApprovalChainMappingStore {
    private final ApprovalChainMappingStore inner;
    private final TtlCache<ApprovalChainMapping> cache;
    private int hits;
    private int misses;

    public CachedApprovalChainMappingStore(
            ApprovalChainMappingStore inner,
            TtlCache<ApprovalChainMapping> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public ApprovalChainMappingStore getInner() {
        return inner;
    }

    public TtlCache<ApprovalChainMapping> getCache() {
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
    public Optional<ApprovalChainMapping> find(String code) {
        ApprovalChainMapping hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            ApprovalChainMapping found = inner.find(code).orElse(null);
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
    public void save(ApprovalChainMapping item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<ApprovalChainMapping> list() {
        return inner.list();
    }
}
