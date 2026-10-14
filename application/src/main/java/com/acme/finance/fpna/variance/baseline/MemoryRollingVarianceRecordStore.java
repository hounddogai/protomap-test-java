package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryRollingVarianceRecordStore implements RollingVarianceRecordStore {
    private final Map<String, RollingVarianceRecord> items;
    private List<String> order;

    public MemoryRollingVarianceRecordStore(Map<String, RollingVarianceRecord> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, RollingVarianceRecord> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<RollingVarianceRecord> find(String code) {
        RollingVarianceRecord found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(RollingVarianceRecord item) {
        if (!items.containsKey(item.getCode())) {
            order.add(item.getCode());
        }
        items.put(item.getCode(), item);
    }

    @Override
    public boolean remove(String code) {
        if (!items.containsKey(code)) {
            return false;
        }
        items.remove(code);
        List<String> kept = new ArrayList<>();
        for (String existing : order) {
            if (!existing.equals(code)) {
                kept.add(existing);
            }
        }
        this.order = kept;
        return true;
    }

    @Override
    public List<RollingVarianceRecord> list() {
        List<RollingVarianceRecord> out = new ArrayList<>();
        for (String key : order) {
            RollingVarianceRecord found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
