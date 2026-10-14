package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackContractNoticeAllowedLabelRule(List<String> allowed) implements FallbackContractNoticeRule {
    @Override
    public List<String> check(FallbackContractNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
