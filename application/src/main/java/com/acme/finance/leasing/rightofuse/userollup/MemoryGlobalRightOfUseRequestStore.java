package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryGlobalRightOfUseRequestStore implements GlobalRightOfUseRequestStore {
    private final Map<String, GlobalRightOfUseRequest> items;
    private List<String> order;

    public MemoryGlobalRightOfUseRequestStore(Map<String, GlobalRightOfUseRequest> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, GlobalRightOfUseRequest> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<GlobalRightOfUseRequest> find(String code) {
        GlobalRightOfUseRequest found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(GlobalRightOfUseRequest item) {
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
    public List<GlobalRightOfUseRequest> list() {
        List<GlobalRightOfUseRequest> out = new ArrayList<>();
        for (String key : order) {
            GlobalRightOfUseRequest found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
