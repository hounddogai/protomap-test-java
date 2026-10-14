package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryExposureSnapshotStore implements ExposureSnapshotStore {
    private final Map<String, ExposureSnapshot> items;
    private List<String> order;

    public MemoryExposureSnapshotStore(Map<String, ExposureSnapshot> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, ExposureSnapshot> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<ExposureSnapshot> find(String code) {
        ExposureSnapshot found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(ExposureSnapshot item) {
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
    public List<ExposureSnapshot> list() {
        List<ExposureSnapshot> out = new ArrayList<>();
        for (String key : order) {
            ExposureSnapshot found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
