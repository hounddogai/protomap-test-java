package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationThresholdAllowedOwnerIdRule(List<String> allowed) implements AttestationThresholdRule {
    @Override
    public List<String> check(AttestationThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is above maximum", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
