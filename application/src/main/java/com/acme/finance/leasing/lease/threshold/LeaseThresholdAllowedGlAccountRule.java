package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LeaseThresholdAllowedGlAccountRule(List<String> allowed) implements LeaseThresholdRule {
    @Override
    public List<String> check(LeaseThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is inconsistent", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
