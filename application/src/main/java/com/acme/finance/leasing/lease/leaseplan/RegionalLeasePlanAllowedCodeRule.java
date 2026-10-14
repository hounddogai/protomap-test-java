package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalLeasePlanAllowedCodeRule(List<String> allowed) implements RegionalLeasePlanRule {
    @Override
    public List<String> check(RegionalLeasePlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
