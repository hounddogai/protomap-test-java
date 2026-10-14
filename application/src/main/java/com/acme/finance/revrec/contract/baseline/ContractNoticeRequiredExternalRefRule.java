package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record ContractNoticeRequiredExternalRefRule(String message) implements ContractNoticeRule {
    @Override
    public List<String> check(ContractNotice item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
