package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryTieredFundDigestStore implements TieredFundDigestStore {
    private final Map<String, TieredFundDigest> items;
    private List<String> order;

    public MemoryTieredFundDigestStore(Map<String, TieredFundDigest> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, TieredFundDigest> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<TieredFundDigest> find(String code) {
        TieredFundDigest found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(TieredFundDigest item) {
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
    public List<TieredFundDigest> list() {
        List<TieredFundDigest> out = new ArrayList<>();
        for (String key : order) {
            TieredFundDigest found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
