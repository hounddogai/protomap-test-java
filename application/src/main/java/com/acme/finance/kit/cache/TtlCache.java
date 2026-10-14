package com.acme.finance.kit.cache;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * TtlCache keeps up to capacity values for ttl seconds each, evicting the oldest first. It is a {@link LinkedHashMap}
 * in insertion order, so the eldest entry is the one to evict, with the time each key expires kept beside it.
 */
public final class TtlCache<V> extends LinkedHashMap<String, V> {
    private final Map<String, Integer> expires = new HashMap<>();
    private final int capacity;
    private final int ttl;
    private final Clock clock;

    public TtlCache(int capacity, int ttl, Clock clock) {
        super(Math.max(16, capacity), 0.75f, false);
        this.capacity = capacity;
        this.ttl = ttl;
        this.clock = clock;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getTtl() {
        return ttl;
    }

    /** The value stored under key, unless it expired, in which case the entry is dropped. */
    public Optional<V> get(String key) {
        Integer deadline = expires.get(key);
        if (deadline == null) {
            return Optional.empty();
        }
        if (clock.now() > deadline) {
            remove(key);
            expires.remove(key);
            return Optional.empty();
        }
        return Optional.ofNullable(super.get(key));
    }

    @Override
    public V put(String key, V value) {
        expires.put(key, clock.now() + ttl);
        return super.put(key, value);
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<String, V> eldest) {
        if (size() <= capacity) {
            return false;
        }
        expires.remove(eldest.getKey());
        return true;
    }

    /** Drops every expired entry and returns how many there were. */
    public int purgeExpired() {
        int now = clock.now();
        int removed = 0;
        for (Iterator<Map.Entry<String, Integer>> it = expires.entrySet().iterator(); it.hasNext(); ) {
            Map.Entry<String, Integer> entry = it.next();
            if (now > entry.getValue()) {
                remove(entry.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }
}
