package com.acme.finance.kit.retry;

public record ExponentialBackoff(int base, double factor, int cap) implements Backoff {
    @Override
    public int delay(int attempt) {
        double delay = (double) base;
        for (int i = 0; i < attempt; i++) {
            delay = delay * factor;
        }
        return Math.min((int) delay, cap);
    }
}
