package com.acme.finance.kit.flags;

import java.util.List;

public record AllowListStrategy(List<String> subjects) implements Strategy {
    @Override
    public boolean allows(String subject) {
        return subjects.contains(subject);
    }
}
