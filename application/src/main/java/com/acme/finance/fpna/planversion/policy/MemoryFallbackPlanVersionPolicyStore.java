package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryFallbackPlanVersionPolicyStore implements FallbackPlanVersionPolicyStore {
    private final Map<String, FallbackPlanVersionPolicy> items;
    private List<String> order;

    public MemoryFallbackPlanVersionPolicyStore(Map<String, FallbackPlanVersionPolicy> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, FallbackPlanVersionPolicy> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<FallbackPlanVersionPolicy> find(String code) {
        FallbackPlanVersionPolicy found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(FallbackPlanVersionPolicy item) {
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
    public List<FallbackPlanVersionPolicy> list() {
        List<FallbackPlanVersionPolicy> out = new ArrayList<>();
        for (String key : order) {
            FallbackPlanVersionPolicy found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
