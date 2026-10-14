package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record EliminationAuditAllowedLabelRule(List<String> allowed) implements EliminationAuditRule {
    @Override
    public List<String> check(EliminationAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
