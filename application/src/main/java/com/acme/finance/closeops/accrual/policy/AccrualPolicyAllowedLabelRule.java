package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualPolicyAllowedLabelRule(List<String> allowed) implements AccrualPolicyRule {
    @Override
    public List<String> check(AccrualPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
