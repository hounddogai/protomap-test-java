package com.acme.finance.kit.flags;

import java.util.List;

public record AnyOf(List<Strategy> parts) implements Strategy {
    @Override
    public boolean allows(String subject) {
        for (Strategy part : parts) {
            if (part.allows(subject)) {
                return true;
            }
        }
        return false;
    }
}
