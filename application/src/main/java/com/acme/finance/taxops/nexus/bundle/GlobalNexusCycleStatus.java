package com.acme.finance.taxops.nexus.bundle;

/** Where a global nexus cycle is in its life cycle. */
public enum GlobalNexusCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalNexusCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
