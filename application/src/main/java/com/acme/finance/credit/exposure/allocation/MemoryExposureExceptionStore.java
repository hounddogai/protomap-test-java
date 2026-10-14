package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryExposureExceptionStore implements ExposureExceptionStore {
    private final Map<String, ExposureException> items;
    private List<String> order;

    public MemoryExposureExceptionStore(Map<String, ExposureException> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, ExposureException> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<ExposureException> find(String code) {
        ExposureException found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(ExposureException item) {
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
    public List<ExposureException> list() {
        List<ExposureException> out = new ArrayList<>();
        for (String key : order) {
            ExposureException found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
