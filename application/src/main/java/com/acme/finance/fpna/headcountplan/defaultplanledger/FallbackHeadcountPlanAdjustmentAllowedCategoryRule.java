package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanAdjustmentAllowedCategoryRule(
        List<String> allowed) implements FallbackHeadcountPlanAdjustmentRule {
    @Override
    public List<String> check(FallbackHeadcountPlanAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is out of range", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
