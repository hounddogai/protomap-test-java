package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractProfileChannelLengthRule(int maxLength) implements BatchedContractProfileRule {
    @Override
    public List<String> check(BatchedContractProfile item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
