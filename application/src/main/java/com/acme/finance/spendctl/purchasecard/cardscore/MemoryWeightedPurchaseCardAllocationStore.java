package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryWeightedPurchaseCardAllocationStore implements WeightedPurchaseCardAllocationStore {
    private final Map<String, WeightedPurchaseCardAllocation> items;
    private List<String> order;

    public MemoryWeightedPurchaseCardAllocationStore(
            Map<String, WeightedPurchaseCardAllocation> items,
            List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, WeightedPurchaseCardAllocation> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<WeightedPurchaseCardAllocation> find(String code) {
        WeightedPurchaseCardAllocation found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(WeightedPurchaseCardAllocation item) {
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
    public List<WeightedPurchaseCardAllocation> list() {
        List<WeightedPurchaseCardAllocation> out = new ArrayList<>();
        for (String key : order) {
            WeightedPurchaseCardAllocation found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
