package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredCashPositionAuditAllowedLabelRule(List<String> allowed) implements TieredCashPositionAuditRule {
    @Override
    public List<String> check(TieredCashPositionAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
