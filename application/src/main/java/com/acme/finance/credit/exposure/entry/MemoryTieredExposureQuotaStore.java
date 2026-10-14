package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryTieredExposureQuotaStore implements TieredExposureQuotaStore {
    private final Map<String, TieredExposureQuota> items;
    private List<String> order;

    public MemoryTieredExposureQuotaStore(Map<String, TieredExposureQuota> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, TieredExposureQuota> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<TieredExposureQuota> find(String code) {
        TieredExposureQuota found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(TieredExposureQuota item) {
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
    public List<TieredExposureQuota> list() {
        List<TieredExposureQuota> out = new ArrayList<>();
        for (String key : order) {
            TieredExposureQuota found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
