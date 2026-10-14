package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryPendingCapitalCallEstimateStore implements PendingCapitalCallEstimateStore {
    private final Map<String, PendingCapitalCallEstimate> items;
    private List<String> order;

    public MemoryPendingCapitalCallEstimateStore(Map<String, PendingCapitalCallEstimate> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, PendingCapitalCallEstimate> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<PendingCapitalCallEstimate> find(String code) {
        PendingCapitalCallEstimate found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(PendingCapitalCallEstimate item) {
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
    public List<PendingCapitalCallEstimate> list() {
        List<PendingCapitalCallEstimate> out = new ArrayList<>();
        for (String key : order) {
            PendingCapitalCallEstimate found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
