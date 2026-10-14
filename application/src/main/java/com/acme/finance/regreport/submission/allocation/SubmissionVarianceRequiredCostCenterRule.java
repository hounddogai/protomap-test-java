package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionVarianceRequiredCostCenterRule(String message) implements SubmissionVarianceRule {
    @Override
    public List<String> check(SubmissionVariance item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
