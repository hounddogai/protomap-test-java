package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentQuotaAllowedCodeRule(List<String> allowed) implements CommitmentQuotaRule {
    @Override
    public List<String> check(CommitmentQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
