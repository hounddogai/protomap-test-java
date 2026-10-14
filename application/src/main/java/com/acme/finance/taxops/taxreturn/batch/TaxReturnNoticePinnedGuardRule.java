package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnNoticePinnedGuardRule(int limit) implements TaxReturnNoticeRule {
    @Override
    public List<String> check(TaxReturnNotice item) {
        if (item.isPinned() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while pinned", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
