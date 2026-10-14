package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationReviewAllowedGlAccountRule(List<String> allowed) implements ReconciliationReviewRule {
    @Override
    public List<String> check(ReconciliationReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is out of range", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
