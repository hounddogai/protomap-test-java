package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTierRequiredRegionRule(String message) implements SubmissionTierRule {
    @Override
    public List<String> check(SubmissionTier item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
