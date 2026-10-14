package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.cache.TtlCache;
import java.util.List;
import java.util.Optional;

/** Serves reads from a short-lived cache in front of another store. */
public final class CachedAttestationScheduleStore implements AttestationScheduleStore {
    private final AttestationScheduleStore inner;
    private final TtlCache<AttestationSchedule> cache;
    private int hits;
    private int misses;

    public CachedAttestationScheduleStore(
            AttestationScheduleStore inner,
            TtlCache<AttestationSchedule> cache,
            int hits,
            int misses) {
        this.inner = inner;
        this.cache = cache;
        this.hits = hits;
        this.misses = misses;
    }

    public AttestationScheduleStore getInner() {
        return inner;
    }

    public TtlCache<AttestationSchedule> getCache() {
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
    public Optional<AttestationSchedule> find(String code) {
        AttestationSchedule hit = cache.get(code).orElse(null);
        if (hit == null) {
            this.misses += 1;
            AttestationSchedule found = inner.find(code).orElse(null);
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
    public void save(AttestationSchedule item) {
        inner.save(item);
        cache.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        // A cached copy expires on its own; reads after a removal may still see it until then.
        return inner.remove(code);
    }

    @Override
    public List<AttestationSchedule> list() {
        return inner.list();
    }
}
