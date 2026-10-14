package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedPlanVersionProfileAllowedLabelRule(List<String> allowed) implements CappedPlanVersionProfileRule {
    @Override
    public List<String> check(CappedPlanVersionProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
