package com.acme.finance.kit.retry;

/** JitterBackoff spreads another backoff's delays by a stable pseudo-random amount. */
public record JitterBackoff(Backoff inner, int spread, String salt) implements Backoff {
    @Override
    public int delay(int attempt) {
        int base = inner.delay(attempt);
        if (spread <= 0) {
            return base;
        }
        int noise = Math.floorMod(String.format("%s:%s", salt, attempt).hashCode(), 1_000_000_007) % spread;
        return base + noise;
    }
}
