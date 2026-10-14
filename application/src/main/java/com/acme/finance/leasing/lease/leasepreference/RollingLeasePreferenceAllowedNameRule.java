package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingLeasePreferenceAllowedNameRule(List<String> allowed) implements RollingLeasePreferenceRule {
    @Override
    public List<String> check(RollingLeasePreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is unknown", item.getName())));
        }
        return new ArrayList<>();
    }
}
