package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record ContractNoticeNameLengthRule(int maxLength) implements ContractNoticeRule {
    @Override
    public List<String> check(ContractNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
