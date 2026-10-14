package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryProvisionCheckpointStore implements ProvisionCheckpointStore {
    private final Map<String, ProvisionCheckpoint> items;
    private List<String> order;

    public MemoryProvisionCheckpointStore(Map<String, ProvisionCheckpoint> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, ProvisionCheckpoint> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<ProvisionCheckpoint> find(String code) {
        ProvisionCheckpoint found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(ProvisionCheckpoint item) {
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
    public List<ProvisionCheckpoint> list() {
        List<ProvisionCheckpoint> out = new ArrayList<>();
        for (String key : order) {
            ProvisionCheckpoint found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
