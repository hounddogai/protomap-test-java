package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingNoticeGlAccountLengthRule(int maxLength) implements BatchedWithholdingNoticeRule {
    @Override
    public List<String> check(BatchedWithholdingNotice item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
