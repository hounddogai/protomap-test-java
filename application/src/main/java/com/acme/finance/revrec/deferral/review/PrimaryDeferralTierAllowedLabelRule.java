package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralTierAllowedLabelRule(List<String> allowed) implements PrimaryDeferralTierRule {
    @Override
    public List<String> check(PrimaryDeferralTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
