package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryRightOfUseVarianceStore implements RightOfUseVarianceStore {
    private final Map<String, RightOfUseVariance> items;
    private List<String> order;

    public MemoryRightOfUseVarianceStore(Map<String, RightOfUseVariance> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, RightOfUseVariance> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<RightOfUseVariance> find(String code) {
        RightOfUseVariance found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(RightOfUseVariance item) {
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
    public List<RightOfUseVariance> list() {
        List<RightOfUseVariance> out = new ArrayList<>();
        for (String key : order) {
            RightOfUseVariance found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
