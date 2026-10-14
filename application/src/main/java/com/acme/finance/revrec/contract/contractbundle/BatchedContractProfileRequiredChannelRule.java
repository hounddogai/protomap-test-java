package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractProfileRequiredChannelRule(String message) implements BatchedContractProfileRule {
    @Override
    public List<String> check(BatchedContractProfile item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
