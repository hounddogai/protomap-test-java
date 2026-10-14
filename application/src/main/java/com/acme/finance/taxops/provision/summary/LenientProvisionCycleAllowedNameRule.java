package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientProvisionCycleAllowedNameRule(List<String> allowed) implements LenientProvisionCycleRule {
    @Override
    public List<String> check(LenientProvisionCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is inconsistent", item.getName())));
        }
        return new ArrayList<>();
    }
}
