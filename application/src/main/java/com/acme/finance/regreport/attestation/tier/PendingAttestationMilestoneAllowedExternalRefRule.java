package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingAttestationMilestoneAllowedExternalRefRule(
        List<String> allowed) implements PendingAttestationMilestoneRule {
    @Override
    public List<String> check(PendingAttestationMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is too long", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
