package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.text.Text;

/** One amortization rollup, with what the planners need to act on it. */
public final class AmortizationRollup {
    private final String code;
    private final String name;
    private final int attempts;
    private final double rate;
    private int version;
    private AmortizationRollupStatus status;

    public AmortizationRollup(
            String code,
            String name,
            int attempts,
            double rate,
            int version,
            AmortizationRollupStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.rate = rate;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getRate() {
        return rate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public AmortizationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationRollupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AmortizationRollupStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round((rate - (double) version) * 100.0) / 100.0;
    }

    public AmortizationRollup copy() {
        return new AmortizationRollup(code, name, attempts, rate, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
