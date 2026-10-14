package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedAccrualAuditAllowedCodeRule(List<String> allowed) implements WeightedAccrualAuditRule {
    @Override
    public List<String> check(WeightedAccrualAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
