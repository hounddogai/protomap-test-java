package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryAdaptiveRightOfUseScheduleStore implements AdaptiveRightOfUseScheduleStore {
    private final Map<String, AdaptiveRightOfUseSchedule> items;
    private List<String> order;

    public MemoryAdaptiveRightOfUseScheduleStore(Map<String, AdaptiveRightOfUseSchedule> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, AdaptiveRightOfUseSchedule> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<AdaptiveRightOfUseSchedule> find(String code) {
        AdaptiveRightOfUseSchedule found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(AdaptiveRightOfUseSchedule item) {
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
    public List<AdaptiveRightOfUseSchedule> list() {
        List<AdaptiveRightOfUseSchedule> out = new ArrayList<>();
        for (String key : order) {
            AdaptiveRightOfUseSchedule found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
