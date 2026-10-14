package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryAdaptivePaymentScheduleScoreStore implements AdaptivePaymentScheduleScoreStore {
    private final Map<String, AdaptivePaymentScheduleScore> items;
    private List<String> order;

    public MemoryAdaptivePaymentScheduleScoreStore(
            Map<String, AdaptivePaymentScheduleScore> items,
            List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, AdaptivePaymentScheduleScore> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<AdaptivePaymentScheduleScore> find(String code) {
        AdaptivePaymentScheduleScore found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(AdaptivePaymentScheduleScore item) {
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
    public List<AdaptivePaymentScheduleScore> list() {
        List<AdaptivePaymentScheduleScore> out = new ArrayList<>();
        for (String key : order) {
            AdaptivePaymentScheduleScore found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
