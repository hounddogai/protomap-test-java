package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingSnapshotTitleLengthRule(int maxLength) implements GlobalFilingSnapshotRule {
    @Override
    public List<String> check(GlobalFilingSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
