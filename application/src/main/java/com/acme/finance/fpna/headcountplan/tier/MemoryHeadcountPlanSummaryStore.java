package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryHeadcountPlanSummaryStore implements HeadcountPlanSummaryStore {
    private final Map<String, HeadcountPlanSummary> items;
    private List<String> order;

    public MemoryHeadcountPlanSummaryStore(Map<String, HeadcountPlanSummary> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, HeadcountPlanSummary> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<HeadcountPlanSummary> find(String code) {
        HeadcountPlanSummary found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(HeadcountPlanSummary item) {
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
    public List<HeadcountPlanSummary> list() {
        List<HeadcountPlanSummary> out = new ArrayList<>();
        for (String key : order) {
            HeadcountPlanSummary found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
