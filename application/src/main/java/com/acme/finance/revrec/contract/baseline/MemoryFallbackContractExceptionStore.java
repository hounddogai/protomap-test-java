package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryFallbackContractExceptionStore implements FallbackContractExceptionStore {
    private final Map<String, FallbackContractException> items;
    private List<String> order;

    public MemoryFallbackContractExceptionStore(Map<String, FallbackContractException> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, FallbackContractException> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<FallbackContractException> find(String code) {
        FallbackContractException found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(FallbackContractException item) {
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
    public List<FallbackContractException> list() {
        List<FallbackContractException> out = new ArrayList<>();
        for (String key : order) {
            FallbackContractException found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
