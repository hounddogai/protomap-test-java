package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryVarianceScheduleStore implements VarianceScheduleStore {
    private final Map<String, VarianceSchedule> items;
    private List<String> order;

    public MemoryVarianceScheduleStore(Map<String, VarianceSchedule> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, VarianceSchedule> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<VarianceSchedule> find(String code) {
        VarianceSchedule found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(VarianceSchedule item) {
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
    public List<VarianceSchedule> list() {
        List<VarianceSchedule> out = new ArrayList<>();
        for (String key : order) {
            VarianceSchedule found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
