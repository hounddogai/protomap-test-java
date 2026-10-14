package com.acme.finance.kit.retry;

import java.util.function.Predicate;

/** Policy retries an operation up to attempts times. */
public record Policy(int attempts, Backoff backoff) {
    /** Calls op until it succeeds and returns how many attempts it took. */
    public int run(Predicate<Integer> op) {
        int waited = 0;
        for (int attempt = 0; attempt < attempts; attempt++) {
            if (op.test(attempt)) {
                return attempt + 1;
            }
            waited += backoff.delay(attempt);
        }
        throw new IllegalStateException(String.format("gave up after %s attempts and %s ms", attempts, waited));
    }

    public int totalDelay() {
        int total = 0;
        for (int attempt = 0; attempt < attempts; attempt++) {
            total += backoff.delay(attempt);
        }
        return total;
    }
}
