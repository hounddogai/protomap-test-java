package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedStandalonePriceLedgerStore implements StandalonePriceLedgerStore {
    private final StandalonePriceLedgerStore inner;
    private final TtlCache<StandalonePriceLedger> cache;
    private int hits;
    private int misses;

    public CachedStandalonePriceLedgerStore(
            StandalonePriceLedgerStore inner,
            TtlCache<StandalonePriceLedger> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public StandalonePriceLedgerStore getInner() {
        return inner;
    }

    public TtlCache<StandalonePriceLedger> getCache() {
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
    public Optional<StandalonePriceLedger> find(String code) {
        StandalonePriceLedger hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            StandalonePriceLedger found = inner.find(code).orElse(null);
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
    public void save(StandalonePriceLedger item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<StandalonePriceLedger> list() {
        return inner.list();
    }
}
