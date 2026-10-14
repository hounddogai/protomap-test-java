package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedDistributionProposalStore implements DistributionProposalStore {
    private final DistributionProposalStore inner;
    private final TtlCache<DistributionProposal> cache;
    private int hits;
    private int misses;

    public CachedDistributionProposalStore(
            DistributionProposalStore inner,
            TtlCache<DistributionProposal> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public DistributionProposalStore getInner() {
        return inner;
    }

    public TtlCache<DistributionProposal> getCache() {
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
    public Optional<DistributionProposal> find(String code) {
        DistributionProposal hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            DistributionProposal found = inner.find(code).orElse(null);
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
    public void save(DistributionProposal item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<DistributionProposal> list() {
        return inner.list();
    }
}
