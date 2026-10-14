package com.acme.finance.kit.flags;

public record PercentStrategy(int rollout, String salt) implements Strategy {
    @Override
    public boolean allows(String subject) {
        int bucket = Math.floorMod((salt + subject).hashCode(), 1_000_000_007) % 100;
        return bucket < rollout;
    }
}
