package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;

/** A strict lease cycle. Its code is unique within a tenant. */
public final class StrictLeaseCycle {
    private final String code;
    private final String label;
    private final String reviewer;
    private final String timezone;
    private final String entityCode;
    private final int batchSize;
    private int version;
    private final int attempts;
    private final double interestRate;
    private StrictLeaseCycleStatus status;

    public StrictLeaseCycle(
            String code,
            String label,
            String reviewer,
            String timezone,
            String entityCode,
            int batchSize,
            int version,
            int attempts,
            double interestRate,
            StrictLeaseCycleStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.timezone = timezone;
        this.entityCode = entityCode;
        this.batchSize = batchSize;
        this.version = version;
        this.attempts = attempts;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public StrictLeaseCycleStatus getStatus() {
        return status;
    }

    public void setStatus(StrictLeaseCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictLeaseCycleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StrictLeaseCycleStatus.IN_REVIEW || next == StrictLeaseCycleStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == StrictLeaseCycleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == StrictLeaseCycleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictLeaseCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict lease cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round((double) attempts * (double) version * 100.0) / 100.0;
    }

    public StrictLeaseCycle copy() {
        return new StrictLeaseCycle(
                code,
                label,
                reviewer,
                timezone,
                entityCode,
                batchSize,
                version,
                attempts,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
