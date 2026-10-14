package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionAdjustmentAllowedCodeRule(
        List<String> allowed) implements StrictSubmissionAdjustmentRule {
    @Override
    public List<String> check(StrictSubmissionAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
