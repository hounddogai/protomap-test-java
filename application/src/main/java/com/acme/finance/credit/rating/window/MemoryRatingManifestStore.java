package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryRatingManifestStore implements RatingManifestStore {
    private final Map<String, RatingManifest> items;
    private List<String> order;

    public MemoryRatingManifestStore(Map<String, RatingManifest> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, RatingManifest> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<RatingManifest> find(String code) {
        RatingManifest found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(RatingManifest item) {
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
    public List<RatingManifest> list() {
        List<RatingManifest> out = new ArrayList<>();
        for (String key : order) {
            RatingManifest found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
