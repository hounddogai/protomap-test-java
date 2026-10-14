package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryPrimaryStandalonePriceRequestStore implements PrimaryStandalonePriceRequestStore {
    private final Map<String, PrimaryStandalonePriceRequest> items;
    private List<String> order;

    public MemoryPrimaryStandalonePriceRequestStore(
            Map<String, PrimaryStandalonePriceRequest> items,
            List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, PrimaryStandalonePriceRequest> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<PrimaryStandalonePriceRequest> find(String code) {
        PrimaryStandalonePriceRequest found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(PrimaryStandalonePriceRequest item) {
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
    public List<PrimaryStandalonePriceRequest> list() {
        List<PrimaryStandalonePriceRequest> out = new ArrayList<>();
        for (String key : order) {
            PrimaryStandalonePriceRequest found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
