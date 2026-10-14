package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ContractVarianceAllowedSourceRule(List<String> allowed) implements ContractVarianceRule {
    @Override
    public List<String> check(ContractVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is missing", item.getSource())));
        }
        return new ArrayList<>();
    }
}
