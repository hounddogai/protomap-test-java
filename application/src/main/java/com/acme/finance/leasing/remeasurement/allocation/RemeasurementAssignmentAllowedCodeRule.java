package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementAssignmentAllowedCodeRule(List<String> allowed) implements RemeasurementAssignmentRule {
    @Override
    public List<String> check(RemeasurementAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
