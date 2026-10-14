package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Keeps records in memory, in the order they were first saved. */
public final class MemoryBatchedContractForecastStore implements BatchedContractForecastStore {
    private final Map<String, BatchedContractForecast> items;
    private List<String> order;

    public MemoryBatchedContractForecastStore(Map<String, BatchedContractForecast> items, List<String> order) {
        this.items = items;
        this.order = order;
    }

    public Map<String, BatchedContractForecast> getItems() {
        return items;
    }

    public List<String> getOrder() {
        return order;
    }

    public void setOrder(List<String> order) {
        this.order = order;
    }

    @Override
    public Optional<BatchedContractForecast> find(String code) {
        BatchedContractForecast found = items.get(code);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(found);
    }

    @Override
    public void save(BatchedContractForecast item) {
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
    public List<BatchedContractForecast> list() {
        List<BatchedContractForecast> out = new ArrayList<>();
        for (String key : order) {
            BatchedContractForecast found = items.get(key);
            if (found == null) {
                continue;
            }
            out.add(found);
        }
        return out;
    }
}
