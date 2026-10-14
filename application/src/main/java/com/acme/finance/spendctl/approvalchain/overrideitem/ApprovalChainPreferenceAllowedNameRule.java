package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainPreferenceAllowedNameRule(List<String> allowed) implements ApprovalChainPreferenceRule {
    @Override
    public List<String> check(ApprovalChainPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is blocked", item.getName())));
        }
        return new ArrayList<>();
    }
}
