package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseRecordRequiredReviewerRule(String message) implements RightOfUseRecordRule {
    @Override
    public List<String> check(RightOfUseRecord item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
