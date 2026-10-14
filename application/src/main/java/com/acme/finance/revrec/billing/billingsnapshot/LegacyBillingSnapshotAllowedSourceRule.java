package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyBillingSnapshotAllowedSourceRule(List<String> allowed) implements LegacyBillingSnapshotRule {
    @Override
    public List<String> check(LegacyBillingSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is missing", item.getSource())));
        }
        return new ArrayList<>();
    }
}
