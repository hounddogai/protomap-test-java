package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionNoticeVisibleGuardRule(int limit) implements ProvisionNoticeRule {
    @Override
    public List<String> check(ProvisionNotice item) {
        if (item.isVisible() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while visible", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
