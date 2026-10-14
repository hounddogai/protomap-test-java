package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationTemplateAllowedNameRule(List<String> allowed) implements ReconciliationTemplateRule {
    @Override
    public List<String> check(ReconciliationTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is missing", item.getName())));
        }
        return new ArrayList<>();
    }
}
