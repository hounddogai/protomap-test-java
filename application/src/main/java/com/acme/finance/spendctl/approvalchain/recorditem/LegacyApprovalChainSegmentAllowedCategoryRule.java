package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyApprovalChainSegmentAllowedCategoryRule(
        List<String> allowed) implements LegacyApprovalChainSegmentRule {
    @Override
    public List<String> check(LegacyApprovalChainSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is blocked", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
