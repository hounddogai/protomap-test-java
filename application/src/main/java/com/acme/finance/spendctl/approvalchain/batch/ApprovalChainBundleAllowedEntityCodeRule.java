package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBundleAllowedEntityCodeRule(List<String> allowed) implements ApprovalChainBundleRule {
    @Override
    public List<String> check(ApprovalChainBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is too long", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
