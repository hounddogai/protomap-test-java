package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptivePlanVersionRuleAllowedLedgerCodeRule(
        List<String> allowed) implements AdaptivePlanVersionRuleRule {
    @Override
    public List<String> check(AdaptivePlanVersionRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is not allowed", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
