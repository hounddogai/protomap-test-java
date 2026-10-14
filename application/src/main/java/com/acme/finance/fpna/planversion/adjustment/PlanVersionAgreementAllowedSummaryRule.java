package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PlanVersionAgreementAllowedSummaryRule(List<String> allowed) implements PlanVersionAgreementRule {
    @Override
    public List<String> check(PlanVersionAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is too long", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
