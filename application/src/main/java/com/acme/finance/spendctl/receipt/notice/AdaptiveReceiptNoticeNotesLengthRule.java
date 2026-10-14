package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptNoticeNotesLengthRule(int maxLength) implements AdaptiveReceiptNoticeRule {
    @Override
    public List<String> check(AdaptiveReceiptNotice item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
