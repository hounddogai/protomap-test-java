package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryAdaptiveEliminationCheckpointStore implements AdaptiveEliminationCheckpointStore {
    private final Map<String, AdaptiveEliminationCheckpoint> items;
    private List<String> order;

    public MemoryAdaptiveEliminationCheckpointStore(
            Map<String, AdaptiveEliminationCheckpoint> items,
            List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, AdaptiveEliminationCheckpoint> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<AdaptiveEliminationCheckpoint> find(String code) {
        AdaptiveEliminationCheckpoint found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(AdaptiveEliminationCheckpoint item) {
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
    public List<AdaptiveEliminationCheckpoint> list() {
        List<AdaptiveEliminationCheckpoint> out = new ArrayList<>();
        for (String key : order) {
            AdaptiveEliminationCheckpoint found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
