package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;

/** A allocation assignment as the allocation team keeps it. */
public final class AllocationAssignment {
    private final String code;
    private final String label;
    private int expiresAt;
    private final String externalRef;
    private final double maximum;
    private final double amount;
    private final int attempts;
    private AllocationAssignmentStatus status;

    public AllocationAssignment(
            String code,
            String label,
            int expiresAt,
            String externalRef,
            double maximum,
            double amount,
            int attempts,
            AllocationAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.externalRef = externalRef;
        this.maximum = maximum;
        this.amount = amount;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getAmount() {
        return amount;
    }

    public int getAttempts() {
        return attempts;
    }

    public AllocationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AllocationAssignmentStatus.IN_PROGRESS || next == AllocationAssignmentStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AllocationAssignmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AllocationAssignmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AllocationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "allocation assignment", code);
    }

    public double adjustedLoad() {
        return Math.round(maximum * (double) attempts * 100.0) / 100.0;
    }

    public AllocationAssignment copy() {
        return new AllocationAssignment(code, label, expiresAt, externalRef, maximum, amount, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
