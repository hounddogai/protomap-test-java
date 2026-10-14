package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ValidationSnapshotRequiredNotesRule(String message) implements ValidationSnapshotRule {
    @Override
    public List<String> check(ValidationSnapshot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
