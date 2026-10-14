package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public record WithholdingNoticeCodeLengthRule(int maxLength) implements WithholdingNoticeRule {
    @Override
    public List<String> check(WithholdingNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
