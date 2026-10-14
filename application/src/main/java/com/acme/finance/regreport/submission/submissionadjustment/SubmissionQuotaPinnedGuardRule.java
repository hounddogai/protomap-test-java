package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionQuotaPinnedGuardRule(int limit) implements SubmissionQuotaRule {
    @Override
    public List<String> check(SubmissionQuota item) {
        if (item.isPinned() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(String.format("limit %s exceeds %s while pinned", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
