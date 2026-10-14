package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ValidationSnapshotNotesLengthRule(int maxLength) implements ValidationSnapshotRule {
    @Override
    public List<String> check(ValidationSnapshot item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
