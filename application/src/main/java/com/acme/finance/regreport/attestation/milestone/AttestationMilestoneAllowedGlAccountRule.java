package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationMilestoneAllowedGlAccountRule(List<String> allowed) implements AttestationMilestoneRule {
    @Override
    public List<String> check(AttestationMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is blocked", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
