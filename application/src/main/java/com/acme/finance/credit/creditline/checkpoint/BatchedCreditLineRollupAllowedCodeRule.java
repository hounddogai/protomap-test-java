package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineRollupAllowedCodeRule(List<String> allowed) implements BatchedCreditLineRollupRule {
    @Override
    public List<String> check(BatchedCreditLineRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
