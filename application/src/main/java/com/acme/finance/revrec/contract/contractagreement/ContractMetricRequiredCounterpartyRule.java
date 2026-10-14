package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public record ContractMetricRequiredCounterpartyRule(String message) implements ContractMetricRule {
    @Override
    public List<String> check(ContractMetric item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
