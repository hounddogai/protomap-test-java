package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ContractRecordRequiredDescriptionRule(String message) implements ContractRecordRule {
    @Override
    public List<String> check(ContractRecord item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
