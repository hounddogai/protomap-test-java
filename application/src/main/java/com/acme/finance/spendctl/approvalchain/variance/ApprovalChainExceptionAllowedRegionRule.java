package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainExceptionAllowedRegionRule(List<String> allowed) implements ApprovalChainExceptionRule {
    @Override
    public List<String> check(ApprovalChainException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is too long", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
