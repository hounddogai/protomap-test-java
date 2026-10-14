package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ValidationSnapshotRequiredTitleRule(String message) implements ValidationSnapshotRule {
    @Override
    public List<String> check(ValidationSnapshot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
