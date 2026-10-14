package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;

/** A scheduled plan version tier. Its code is unique within a tenant. */
public final class ScheduledPlanVersionTier {
    private final String code;
    private final String name;
    private final int limit;
    private final String ledgerCode;
    private final int retries;
    private final int tenorDays;
    private ScheduledPlanVersionTierStatus status;

    public ScheduledPlanVersionTier(
            String code,
            String name,
            int limit,
            String ledgerCode,
            int retries,
            int tenorDays,
            ScheduledPlanVersionTierStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.ledgerCode = ledgerCode;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getRetries() {
        return retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public ScheduledPlanVersionTierStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPlanVersionTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledPlanVersionTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPlanVersionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled plan version tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled plan version tier", code);
    }

    public double weightedValue() {
        return Math.round(((double) retries - (double) limit) * 100.0) / 100.0;
    }

    public ScheduledPlanVersionTier copy() {
        return new ScheduledPlanVersionTier(code, name, limit, ledgerCode, retries, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
