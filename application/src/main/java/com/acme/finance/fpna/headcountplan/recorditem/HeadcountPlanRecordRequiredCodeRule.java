package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanRecordRequiredCodeRule(String message) implements HeadcountPlanRecordRule {
    @Override
    public List<String> check(HeadcountPlanRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
