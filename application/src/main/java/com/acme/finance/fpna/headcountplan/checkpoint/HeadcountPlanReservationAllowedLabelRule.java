package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanReservationAllowedLabelRule(List<String> allowed) implements HeadcountPlanReservationRule {
    @Override
    public List<String> check(HeadcountPlanReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
