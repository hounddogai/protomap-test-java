package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryWithholdingReviewStore implements WithholdingReviewStore {
    private final Map<String, WithholdingReview> items;
    private List<String> order;

    public MemoryWithholdingReviewStore(Map<String, WithholdingReview> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, WithholdingReview> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<WithholdingReview> find(String code) {
        WithholdingReview found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(WithholdingReview item) {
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
    public List<WithholdingReview> list() {
        List<WithholdingReview> out = new ArrayList<>();
        for (String key : order) {
            WithholdingReview found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
