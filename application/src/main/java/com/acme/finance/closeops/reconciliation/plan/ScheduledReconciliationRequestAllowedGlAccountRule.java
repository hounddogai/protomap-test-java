package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationRequestAllowedGlAccountRule(
        List<String> allowed) implements ScheduledReconciliationRequestRule {
    @Override
    public List<String> check(ScheduledReconciliationRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is unknown", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
