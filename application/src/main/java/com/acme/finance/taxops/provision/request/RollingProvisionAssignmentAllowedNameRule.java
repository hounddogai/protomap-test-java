package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingProvisionAssignmentAllowedNameRule(
        List<String> allowed) implements RollingProvisionAssignmentRule {
    @Override
    public List<String> check(RollingProvisionAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
