package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualLeaseBaselineAllowedCodeRule(List<String> allowed) implements ManualLeaseBaselineRule {
    @Override
    public List<String> check(ManualLeaseBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
