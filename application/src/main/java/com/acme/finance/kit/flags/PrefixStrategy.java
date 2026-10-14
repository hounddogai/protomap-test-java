package com.acme.finance.kit.flags;

public record PrefixStrategy(String prefix) implements Strategy {
    @Override
    public boolean allows(String subject) {
        return subject.startsWith(prefix);
    }
}
