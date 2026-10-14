package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationBundleAllowedCodeRule(List<String> allowed) implements ReconciliationBundleRule {
    @Override
    public List<String> check(ReconciliationBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
