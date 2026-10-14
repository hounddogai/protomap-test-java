package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryCollateralPolicyStore implements CollateralPolicyStore {
    private final Map<String, CollateralPolicy> items;
    private List<String> order;

    public MemoryCollateralPolicyStore(Map<String, CollateralPolicy> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, CollateralPolicy> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<CollateralPolicy> find(String code) {
        CollateralPolicy found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(CollateralPolicy item) {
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
    public List<CollateralPolicy> list() {
        List<CollateralPolicy> out = new ArrayList<>();
        for (String key : order) {
            CollateralPolicy found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
