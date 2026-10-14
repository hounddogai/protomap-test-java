package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedSeasonalJournalForecastStore implements SeasonalJournalForecastStore {
    private final SeasonalJournalForecastStore inner;
    private final TtlCache<SeasonalJournalForecast> cache;
    private int hits;
    private int misses;

    public CachedSeasonalJournalForecastStore(
            SeasonalJournalForecastStore inner,
            TtlCache<SeasonalJournalForecast> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public SeasonalJournalForecastStore getInner() {
        return inner;
    }

    public TtlCache<SeasonalJournalForecast> getCache() {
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
    public Optional<SeasonalJournalForecast> find(String code) {
        SeasonalJournalForecast hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            SeasonalJournalForecast found = inner.find(code).orElse(null);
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
    public void save(SeasonalJournalForecast item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<SeasonalJournalForecast> list() {
        return inner.list();
    }
}
