package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAdjustmentAllowedCodeRule(List<String> allowed) implements HeadcountPlanAdjustmentRule {
    @Override
    public List<String> check(HeadcountPlanAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
