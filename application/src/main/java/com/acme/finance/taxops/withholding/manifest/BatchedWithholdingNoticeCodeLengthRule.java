package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingNoticeCodeLengthRule(int maxLength) implements BatchedWithholdingNoticeRule {
    @Override
    public List<String> check(BatchedWithholdingNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
