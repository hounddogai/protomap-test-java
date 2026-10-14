package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryAdaptiveExposureBundleStore implements AdaptiveExposureBundleStore {
    private final Map<String, AdaptiveExposureBundle> items;
    private List<String> order;

    public MemoryAdaptiveExposureBundleStore(Map<String, AdaptiveExposureBundle> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, AdaptiveExposureBundle> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<AdaptiveExposureBundle> find(String code) {
        AdaptiveExposureBundle found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(AdaptiveExposureBundle item) {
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
    public List<AdaptiveExposureBundle> list() {
        List<AdaptiveExposureBundle> out = new ArrayList<>();
        for (String key : order) {
            AdaptiveExposureBundle found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
