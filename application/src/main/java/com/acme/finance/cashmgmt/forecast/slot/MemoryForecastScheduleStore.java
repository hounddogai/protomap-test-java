package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryForecastScheduleStore implements ForecastScheduleStore {
    private final Map<String, ForecastSchedule> items;
    private List<String> order;

    public MemoryForecastScheduleStore(Map<String, ForecastSchedule> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, ForecastSchedule> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<ForecastSchedule> find(String code) {
        ForecastSchedule found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(ForecastSchedule item) {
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
    public List<ForecastSchedule> list() {
        List<ForecastSchedule> out = new ArrayList<>();
        for (String key : order) {
            ForecastSchedule found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
