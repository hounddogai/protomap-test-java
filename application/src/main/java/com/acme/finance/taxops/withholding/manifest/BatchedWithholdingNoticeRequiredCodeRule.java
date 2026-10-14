package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingNoticeRequiredCodeRule(String message) implements BatchedWithholdingNoticeRule {
    @Override
    public List<String> check(BatchedWithholdingNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
