package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public record TemplateEstimateApprovedGuardRule(int limit) implements TemplateEstimateRule {
    @Override
    public List<String> check(TemplateEstimate item) {
        if (item.isApproved() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while approved", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
