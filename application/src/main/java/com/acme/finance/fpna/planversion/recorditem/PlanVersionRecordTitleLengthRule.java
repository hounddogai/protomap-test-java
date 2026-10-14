package com.acme.finance.fpna.planversion.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionRecordTitleLengthRule(int maxLength) implements PlanVersionRecordRule {
    @Override
    public List<String> check(PlanVersionRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
