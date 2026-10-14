package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationPreferenceAllowedNameRule(
        List<String> allowed) implements LenientReconciliationPreferenceRule {
    @Override
    public List<String> check(LenientReconciliationPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is too long", item.getName())));
        }
        return new ArrayList<>();
    }
}
