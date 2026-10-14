package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundNoticePinnedGuardRule(int limit) implements FundNoticeRule {
    @Override
    public List<String> check(FundNotice item) {
        if (item.isPinned() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while pinned", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
