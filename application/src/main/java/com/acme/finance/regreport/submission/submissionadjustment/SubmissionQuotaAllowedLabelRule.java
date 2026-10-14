package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionQuotaAllowedLabelRule(List<String> allowed) implements SubmissionQuotaRule {
    @Override
    public List<String> check(SubmissionQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
