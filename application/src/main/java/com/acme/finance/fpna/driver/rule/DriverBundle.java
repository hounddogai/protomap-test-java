package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;

/** One driver bundle, with what the planners need to act on it. */
public final class DriverBundle {
    private String code;
    private String label;
    private final double approvalLimit;
    private final int retries;
    private final int graceDays;
    private String entityCode;
    private final int attempts;
    private final int capacity;
    private DriverBundleStatus status;

    public DriverBundle(
            String code,
            String label,
            double approvalLimit,
            int retries,
            int graceDays,
            String entityCode,
            int attempts,
            int capacity,
            DriverBundleStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.retries = retries;
        this.graceDays = graceDays;
        this.entityCode = entityCode;
        this.attempts = attempts;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getRetries() {
        return retries;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getCapacity() {
        return capacity;
    }

    public DriverBundleStatus getStatus() {
        return status;
    }

    public void setStatus(DriverBundleStatus status) {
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

    public boolean canMoveTo(DriverBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DriverBundleStatus.IN_REVIEW || next == DriverBundleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DriverBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DriverBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) retries + approvalLimit) * 100.0) / 100.0;
    }

    public DriverBundle copy() {
        return new DriverBundle(code, label, approvalLimit, retries, graceDays, entityCode, attempts, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
