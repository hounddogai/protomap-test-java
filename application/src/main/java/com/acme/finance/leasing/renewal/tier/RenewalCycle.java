package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;

/** One renewal cycle, with what the planners need to act on it. */
public final class RenewalCycle {
    private final String code;
    private final String name;
    private final int retries;
    private final boolean approved;
    private int endsAt;
    private RenewalCycleStatus status;

    public RenewalCycle(
            String code,
            String name,
            int retries,
            boolean approved,
            int endsAt,
            RenewalCycleStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.approved = approved;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public RenewalCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalCycleStatus status) {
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

    public boolean canMoveTo(RenewalCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RenewalCycleStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(RenewalCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) endsAt + (double) retries) * 100.0) / 100.0;
    }

    public RenewalCycle copy() {
        return new RenewalCycle(code, name, retries, approved, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
