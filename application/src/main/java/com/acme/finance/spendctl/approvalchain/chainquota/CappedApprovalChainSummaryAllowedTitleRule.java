package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainSummaryAllowedTitleRule(
        List<String> allowed) implements CappedApprovalChainSummaryRule {
    @Override
    public List<String> check(CappedApprovalChainSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
