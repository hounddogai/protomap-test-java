package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FundNoticeAllowedTimezoneRule(List<String> allowed) implements FundNoticeRule {
    @Override
    public List<String> check(FundNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is unknown", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
