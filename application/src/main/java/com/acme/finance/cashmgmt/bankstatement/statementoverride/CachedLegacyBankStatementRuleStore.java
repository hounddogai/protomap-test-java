package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedLegacyBankStatementRuleStore implements LegacyBankStatementRuleStore {
    private final LegacyBankStatementRuleStore inner;
    private final TtlCache<LegacyBankStatementRule> cache;
    private int hits;
    private int misses;

    public CachedLegacyBankStatementRuleStore(
            LegacyBankStatementRuleStore inner,
            TtlCache<LegacyBankStatementRule> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public LegacyBankStatementRuleStore getInner() {
        return inner;
    }

    public TtlCache<LegacyBankStatementRule> getCache() {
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
    public Optional<LegacyBankStatementRule> find(String code) {
        LegacyBankStatementRule hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            LegacyBankStatementRule found = inner.find(code).orElse(null);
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
    public void save(LegacyBankStatementRule item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<LegacyBankStatementRule> list() {
        return inner.list();
    }
}
