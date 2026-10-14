package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardSnapshotAllowedTimezoneRule(
        List<String> allowed) implements FallbackPurchaseCardSnapshotRule {
    @Override
    public List<String> check(FallbackPurchaseCardSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is missing", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
