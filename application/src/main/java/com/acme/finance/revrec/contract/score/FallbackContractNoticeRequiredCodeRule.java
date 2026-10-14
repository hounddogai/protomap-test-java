package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractNoticeRequiredCodeRule(String message) implements FallbackContractNoticeRule {
    @Override
    public List<String> check(FallbackContractNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
