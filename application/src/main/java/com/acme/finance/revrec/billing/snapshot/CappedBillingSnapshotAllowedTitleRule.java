package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedBillingSnapshotAllowedTitleRule(List<String> allowed) implements CappedBillingSnapshotRule {
    @Override
    public List<String> check(CappedBillingSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
