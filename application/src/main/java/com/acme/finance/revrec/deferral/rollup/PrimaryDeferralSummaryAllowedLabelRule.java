package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralSummaryAllowedLabelRule(List<String> allowed) implements PrimaryDeferralSummaryRule {
    @Override
    public List<String> check(PrimaryDeferralSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
