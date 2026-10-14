package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationAgreementAllowedCategoryRule(
        List<String> allowed) implements DefaultReconciliationAgreementRule {
    @Override
    public List<String> check(DefaultReconciliationAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is out of range", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
