package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record PrimaryScheduleBatchTitleLengthRule(int maxLength) implements PrimaryScheduleBatchRule {
    @Override
    public List<String> check(PrimaryScheduleBatch item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
