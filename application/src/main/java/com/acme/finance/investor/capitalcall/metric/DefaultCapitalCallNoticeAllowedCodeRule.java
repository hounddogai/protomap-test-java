package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallNoticeAllowedCodeRule(List<String> allowed) implements DefaultCapitalCallNoticeRule {
    @Override
    public List<String> check(DefaultCapitalCallNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
