package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanGroupAllowedLabelRule(List<String> allowed) implements HeadcountPlanGroupRule {
    @Override
    public List<String> check(HeadcountPlanGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
