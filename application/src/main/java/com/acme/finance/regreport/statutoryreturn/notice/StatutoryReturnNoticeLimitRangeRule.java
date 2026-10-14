package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnNoticeLimitRangeRule(int min, int max) implements StatutoryReturnNoticeRule {
    @Override
    public List<String> check(StatutoryReturnNotice item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
