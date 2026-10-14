package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.text.Text;

/** The record of a rating target and its current status. */
public final class RatingTarget {
    private final String code;
    private String label;
    private final double maximum;
    private int priority;
    private String glAccount;
    private RatingTargetStatus status;

    public RatingTarget(
            String code,
            String label,
            double maximum,
            int priority,
            String glAccount,
            RatingTargetStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.priority = priority;
        this.glAccount = glAccount;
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

    public double getMaximum() {
        return maximum;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public RatingTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RatingTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingTargetStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RatingTargetStatus.READY;
            }
            case READY -> {
                return next == RatingTargetStatus.DRAINING || next == RatingTargetStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round((double) priority * maximum * 100.0) / 100.0;
    }

    public RatingTarget copy() {
        return new RatingTarget(code, label, maximum, priority, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
