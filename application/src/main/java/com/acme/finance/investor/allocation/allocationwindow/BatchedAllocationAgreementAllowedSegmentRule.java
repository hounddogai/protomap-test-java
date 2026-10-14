package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationAgreementAllowedSegmentRule(
        List<String> allowed) implements BatchedAllocationAgreementRule {
    @Override
    public List<String> check(BatchedAllocationAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is not allowed", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
