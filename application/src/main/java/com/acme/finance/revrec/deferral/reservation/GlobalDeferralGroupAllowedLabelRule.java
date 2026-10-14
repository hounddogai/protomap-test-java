package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralGroupAllowedLabelRule(List<String> allowed) implements GlobalDeferralGroupRule {
    @Override
    public List<String> check(GlobalDeferralGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
