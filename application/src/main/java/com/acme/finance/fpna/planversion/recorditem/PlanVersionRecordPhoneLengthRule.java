package com.acme.finance.fpna.planversion.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionRecordPhoneLengthRule(int maxLength) implements PlanVersionRecordRule {
    @Override
    public List<String> check(PlanVersionRecord item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
