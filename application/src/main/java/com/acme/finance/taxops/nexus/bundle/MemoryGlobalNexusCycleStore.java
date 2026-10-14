package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryGlobalNexusCycleStore implements GlobalNexusCycleStore {
    private final Map<String, GlobalNexusCycle> items;
    private List<String> order;

    public MemoryGlobalNexusCycleStore(Map<String, GlobalNexusCycle> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, GlobalNexusCycle> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<GlobalNexusCycle> find(String code) {
        GlobalNexusCycle found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(GlobalNexusCycle item) {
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
    public List<GlobalNexusCycle> list() {
        List<GlobalNexusCycle> out = new ArrayList<>();
        for (String key : order) {
            GlobalNexusCycle found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
