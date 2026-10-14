package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryFallbackConsolidationRollupStore implements FallbackConsolidationRollupStore {
    private final Map<String, FallbackConsolidationRollup> items;
    private List<String> order;

    public MemoryFallbackConsolidationRollupStore(Map<String, FallbackConsolidationRollup> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, FallbackConsolidationRollup> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<FallbackConsolidationRollup> find(String code) {
        FallbackConsolidationRollup found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(FallbackConsolidationRollup item) {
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
    public List<FallbackConsolidationRollup> list() {
        List<FallbackConsolidationRollup> out = new ArrayList<>();
        for (String key : order) {
            FallbackConsolidationRollup found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
