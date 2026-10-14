package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptNoticeRequiredCodeRule(String message) implements AdaptiveReceiptNoticeRule {
    @Override
    public List<String> check(AdaptiveReceiptNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
