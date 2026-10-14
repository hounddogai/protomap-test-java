package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryPrimaryAllocationAdjustmentStore implements PrimaryAllocationAdjustmentStore {
    private final Map<String, PrimaryAllocationAdjustment> items;
    private List<String> order;

    public MemoryPrimaryAllocationAdjustmentStore(Map<String, PrimaryAllocationAdjustment> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, PrimaryAllocationAdjustment> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<PrimaryAllocationAdjustment> find(String code) {
        PrimaryAllocationAdjustment found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(PrimaryAllocationAdjustment item) {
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
    public List<PrimaryAllocationAdjustment> list() {
        List<PrimaryAllocationAdjustment> out = new ArrayList<>();
        for (String key : order) {
            PrimaryAllocationAdjustment found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
