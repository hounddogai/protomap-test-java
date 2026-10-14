package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleBatchAllowedInvoiceRefRule(List<String> allowed) implements SeasonalScheduleBatchRule {
    @Override
    public List<String> check(SeasonalScheduleBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is stale", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
