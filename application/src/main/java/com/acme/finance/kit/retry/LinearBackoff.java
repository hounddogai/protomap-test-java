package com.acme.finance.kit.retry;

public record LinearBackoff(int step, int cap) implements Backoff {
    @Override
    public int delay(int attempt) {
        return Math.min(step * (attempt + 1), cap);
    }
}
