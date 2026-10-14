package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackRenewalPolicyAllowedLabelRule(List<String> allowed) implements FallbackRenewalPolicyRule {
    @Override
    public List<String> check(FallbackRenewalPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
