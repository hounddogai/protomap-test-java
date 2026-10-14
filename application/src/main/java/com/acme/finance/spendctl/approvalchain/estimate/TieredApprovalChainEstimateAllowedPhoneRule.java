package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainEstimateAllowedPhoneRule(
        List<String> allowed) implements TieredApprovalChainEstimateRule {
    @Override
    public List<String> check(TieredApprovalChainEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is stale", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
