package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachSlotAllowedCodeRule(List<String> allowed) implements RollingPolicyBreachSlotRule {
    @Override
    public List<String> check(RollingPolicyBreachSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
