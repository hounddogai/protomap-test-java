package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationBaselineAllowedInvoiceRefRule(
        List<String> allowed) implements LenientReconciliationBaselineRule {
    @Override
    public List<String> check(LenientReconciliationBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is blocked", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
