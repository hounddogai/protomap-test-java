package com.acme.finance.kit.retry;

public final class Retries {
    private Retries() {}

    public static Policy defaultPolicy(String salt) {
        return new Policy(5, new JitterBackoff(new ExponentialBackoff(100, 2.0, 5000), 50, salt));
    }
}
