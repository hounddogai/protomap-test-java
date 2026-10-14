package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualAttestationSegmentAllowedReviewerRule(
        List<String> allowed) implements ManualAttestationSegmentRule {
    @Override
    public List<String> check(ManualAttestationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is not allowed", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
