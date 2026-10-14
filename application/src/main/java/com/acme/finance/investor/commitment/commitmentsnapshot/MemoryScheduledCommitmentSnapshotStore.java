package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryScheduledCommitmentSnapshotStore implements ScheduledCommitmentSnapshotStore {
    private final Map<String, ScheduledCommitmentSnapshot> items;
    private List<String> order;

    public MemoryScheduledCommitmentSnapshotStore(Map<String, ScheduledCommitmentSnapshot> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, ScheduledCommitmentSnapshot> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<ScheduledCommitmentSnapshot> find(String code) {
        ScheduledCommitmentSnapshot found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(ScheduledCommitmentSnapshot item) {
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
    public List<ScheduledCommitmentSnapshot> list() {
        List<ScheduledCommitmentSnapshot> out = new ArrayList<>();
        for (String key : order) {
            ScheduledCommitmentSnapshot found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
