package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.List;

public record RollingNavWindowActiveGuardRule(int limit) implements RollingNavWindowRule {
    @Override
    public List<String> check(RollingNavWindow item) {
        if (item.isActive() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while active", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
