package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.text.Text;

/** A deferral exception as the deferral team keeps it. */
public final class DeferralException {
    private final String code;
    private final String label;
    private final boolean active;
    private final String name;
    private final int priority;
    private final int sequence;
    private final double amount;
    private final boolean approved;
    private final double score;
    private DeferralExceptionStatus status;

    public DeferralException(
            String code,
            String label,
            boolean active,
            String name,
            int priority,
            int sequence,
            double amount,
            boolean approved,
            double score,
            DeferralExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.name = name;
        this.priority = priority;
        this.sequence = sequence;
        this.amount = amount;
        this.approved = approved;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public int getSequence() {
        return sequence;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getScore() {
        return score;
    }

    public DeferralExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralExceptionStatus status) {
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

    public boolean canMoveTo(DeferralExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DeferralExceptionStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == DeferralExceptionStatus.SUSPENDED || next == DeferralExceptionStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == DeferralExceptionStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DeferralExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round((score - amount) * 100.0) / 100.0;
    }

    public DeferralException copy() {
        return new DeferralException(code, label, active, name, priority, sequence, amount, approved, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
