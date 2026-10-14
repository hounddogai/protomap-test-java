package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDigestAllowedCategoryRule(List<String> allowed) implements ApprovalChainDigestRule {
    @Override
    public List<String> check(ApprovalChainDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is not allowed", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
