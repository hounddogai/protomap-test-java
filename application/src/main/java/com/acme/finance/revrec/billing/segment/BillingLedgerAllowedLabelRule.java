package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingLedgerAllowedLabelRule(List<String> allowed) implements BillingLedgerRule {
    @Override
    public List<String> check(BillingLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
