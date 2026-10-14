package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingEntryAllowedSourceRule(List<String> allowed) implements BillingEntryRule {
    @Override
    public List<String> check(BillingEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is inconsistent", item.getSource())));
        }
        return new ArrayList<>();
    }
}
