package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalPlanVersionPreferenceAllowedCodeRule(
        List<String> allowed) implements GlobalPlanVersionPreferenceRule {
    @Override
    public List<String> check(GlobalPlanVersionPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
