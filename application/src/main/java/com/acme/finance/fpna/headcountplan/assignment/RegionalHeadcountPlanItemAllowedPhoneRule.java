package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanItemAllowedPhoneRule(List<String> allowed) implements RegionalHeadcountPlanItemRule {
    @Override
    public List<String> check(RegionalHeadcountPlanItem item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is too long", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
