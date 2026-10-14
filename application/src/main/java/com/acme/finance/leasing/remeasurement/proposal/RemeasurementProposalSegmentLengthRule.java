package com.acme.finance.leasing.remeasurement.proposal;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementProposalSegmentLengthRule(int maxLength) implements RemeasurementProposalRule {
    @Override
    public List<String> check(RemeasurementProposal item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
