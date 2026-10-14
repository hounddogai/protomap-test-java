package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultApprovalChainProfileAllowedLabelRule(
        List<String> allowed) implements DefaultApprovalChainProfileRule {
    @Override
    public List<String> check(DefaultApprovalChainProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
