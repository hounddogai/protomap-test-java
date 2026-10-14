package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionMilestoneAllowedRegionRule(List<String> allowed) implements SubmissionMilestoneRule {
    @Override
    public List<String> check(SubmissionMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is inconsistent", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
