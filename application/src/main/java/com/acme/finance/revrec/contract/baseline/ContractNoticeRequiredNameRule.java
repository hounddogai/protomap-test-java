package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record ContractNoticeRequiredNameRule(String message) implements ContractNoticeRule {
    @Override
    public List<String> check(ContractNotice item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
