package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionCycleAllowedLabelRule(List<String> allowed) implements ProvisionCycleRule {
    @Override
    public List<String> check(ProvisionCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
