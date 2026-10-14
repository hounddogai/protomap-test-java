package com.acme.finance.kit.retry;

public record ConstantBackoff(int millis) implements Backoff {
    @Override
    public int delay(int attempt) {
        return millis;
    }
}
