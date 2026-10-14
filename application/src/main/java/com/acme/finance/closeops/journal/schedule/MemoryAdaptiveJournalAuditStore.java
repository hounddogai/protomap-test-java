package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryAdaptiveJournalAuditStore implements AdaptiveJournalAuditStore {
    private final Map<String, AdaptiveJournalAudit> items;
    private List<String> order;

    public MemoryAdaptiveJournalAuditStore(Map<String, AdaptiveJournalAudit> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, AdaptiveJournalAudit> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<AdaptiveJournalAudit> find(String code) {
        AdaptiveJournalAudit found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(AdaptiveJournalAudit item) {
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
    public List<AdaptiveJournalAudit> list() {
        List<AdaptiveJournalAudit> out = new ArrayList<>();
        for (String key : order) {
            AdaptiveJournalAudit found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
