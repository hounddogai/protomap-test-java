package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanLedgerAllowedTitleRule(
        List<String> allowed) implements PendingHeadcountPlanLedgerRule {
    @Override
    public List<String> check(PendingHeadcountPlanLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is blocked", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
