package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryPrimaryTaxReturnDigestStore implements PrimaryTaxReturnDigestStore {
    private final Map<String, PrimaryTaxReturnDigest> items;
    private List<String> order;

    public MemoryPrimaryTaxReturnDigestStore(Map<String, PrimaryTaxReturnDigest> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, PrimaryTaxReturnDigest> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<PrimaryTaxReturnDigest> find(String code) {
        PrimaryTaxReturnDigest found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(PrimaryTaxReturnDigest item) {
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
    public List<PrimaryTaxReturnDigest> list() {
        List<PrimaryTaxReturnDigest> out = new ArrayList<>();
        for (String key : order) {
            PrimaryTaxReturnDigest found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
