package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryAdaptiveProvisionCheckpointStore implements AdaptiveProvisionCheckpointStore {
    private final Map<String, AdaptiveProvisionCheckpoint> items;
    private List<String> order;

    public MemoryAdaptiveProvisionCheckpointStore(Map<String, AdaptiveProvisionCheckpoint> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, AdaptiveProvisionCheckpoint> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<AdaptiveProvisionCheckpoint> find(String code) {
        AdaptiveProvisionCheckpoint found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(AdaptiveProvisionCheckpoint item) {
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
    public List<AdaptiveProvisionCheckpoint> list() {
        List<AdaptiveProvisionCheckpoint> out = new ArrayList<>();
        for (String key : order) {
            AdaptiveProvisionCheckpoint found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
