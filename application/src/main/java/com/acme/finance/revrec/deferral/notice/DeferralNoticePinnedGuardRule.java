package com.acme.finance.revrec.deferral.notice;

import java.util.ArrayList;
import java.util.List;

public record DeferralNoticePinnedGuardRule(double limit) implements DeferralNoticeRule {
    @Override
    public List<String> check(DeferralNotice item) {
        if (item.isPinned() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while pinned", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
