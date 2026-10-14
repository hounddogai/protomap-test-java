package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationSegmentAllowedNameRule(List<String> allowed) implements AttestationSegmentRule {
    @Override
    public List<String> check(AttestationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
