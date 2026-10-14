package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAuditNotesLengthRule(int maxLength) implements ManualRightOfUseAuditRule {
    @Override
    public List<String> check(ManualRightOfUseAudit item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
