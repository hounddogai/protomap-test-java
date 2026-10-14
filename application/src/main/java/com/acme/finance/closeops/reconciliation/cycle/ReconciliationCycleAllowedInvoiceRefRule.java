package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationCycleAllowedInvoiceRefRule(List<String> allowed) implements ReconciliationCycleRule {
    @Override
    public List<String> check(ReconciliationCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is inconsistent", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
