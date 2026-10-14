package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainThresholdAllowedSummaryRule(List<String> allowed) implements ApprovalChainThresholdRule {
    @Override
    public List<String> check(ApprovalChainThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is too long", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
