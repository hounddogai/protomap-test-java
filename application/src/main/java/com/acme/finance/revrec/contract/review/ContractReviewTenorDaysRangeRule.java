package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public record ContractReviewTenorDaysRangeRule(int min, int max) implements ContractReviewRule {
    @Override
    public List<String> check(ContractReview item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
