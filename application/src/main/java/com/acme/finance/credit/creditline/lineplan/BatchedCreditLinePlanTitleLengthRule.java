package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLinePlanTitleLengthRule(int maxLength) implements BatchedCreditLinePlanRule {
    @Override
    public List<String> check(BatchedCreditLinePlan item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
