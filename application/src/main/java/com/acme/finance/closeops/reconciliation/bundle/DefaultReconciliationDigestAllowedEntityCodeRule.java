package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationDigestAllowedEntityCodeRule(
        List<String> allowed) implements DefaultReconciliationDigestRule {
    @Override
    public List<String> check(DefaultReconciliationDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is stale", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
