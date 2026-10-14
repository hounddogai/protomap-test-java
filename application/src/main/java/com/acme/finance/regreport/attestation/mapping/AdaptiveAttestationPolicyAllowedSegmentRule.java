package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationPolicyAllowedSegmentRule(
        List<String> allowed) implements AdaptiveAttestationPolicyRule {
    @Override
    public List<String> check(AdaptiveAttestationPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is above maximum", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
