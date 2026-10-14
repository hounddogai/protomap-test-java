package com.acme.finance.kit.retry;

/** Backoff says how many milliseconds to wait before the next attempt. */
public interface Backoff {
    int delay(int attempt);
}
