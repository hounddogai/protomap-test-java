package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantRecordTitleLengthRule(int maxLength) implements ManualCovenantRecordRule {
    @Override
    public List<String> check(ManualCovenantRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
