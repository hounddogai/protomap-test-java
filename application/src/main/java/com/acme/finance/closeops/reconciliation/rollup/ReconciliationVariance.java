package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;

/** One reconciliation variance, with what the planners need to act on it. */
public final class ReconciliationVariance {
    private final String code;
    private String label;
    private final int attempts;
    private int priority;
    private final double maximum;
    private final double exposure;
    private final boolean approved;
    private ReconciliationVarianceStatus status;

    public ReconciliationVariance(
            String code,
            String label,
            int attempts,
            int priority,
            double maximum,
            double exposure,
            boolean approved,
            ReconciliationVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.priority = priority;
        this.maximum = maximum;
        this.exposure = exposure;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isApproved() {
        return approved;
    }

    public ReconciliationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReconciliationVarianceStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ReconciliationVarianceStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round((double) priority * exposure * 100.0) / 100.0;
    }

    public ReconciliationVariance copy() {
        return new ReconciliationVariance(code, label, attempts, priority, maximum, exposure, approved, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
