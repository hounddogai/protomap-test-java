package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingSnapshotAllowedInvoiceRefRule(List<String> allowed) implements FilingSnapshotRule {
    @Override
    public List<String> check(FilingSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is blocked", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
