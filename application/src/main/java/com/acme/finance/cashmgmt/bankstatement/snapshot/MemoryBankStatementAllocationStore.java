package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryBankStatementAllocationStore implements BankStatementAllocationStore {
    private final Map<String, BankStatementAllocation> items;
    private List<String> order;

    public MemoryBankStatementAllocationStore(Map<String, BankStatementAllocation> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, BankStatementAllocation> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<BankStatementAllocation> find(String code) {
        BankStatementAllocation found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(BankStatementAllocation item) {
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
    public List<BankStatementAllocation> list() {
        List<BankStatementAllocation> out = new ArrayList<>();
        for (String key : order) {
            BankStatementAllocation found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
