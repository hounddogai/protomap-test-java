package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedCovenantNoticeAllowedCodeRule(List<String> allowed) implements BatchedCovenantNoticeRule {
    @Override
    public List<String> check(BatchedCovenantNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
