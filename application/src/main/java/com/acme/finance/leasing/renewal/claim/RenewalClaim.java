package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.text.Text;

/** One renewal claim, with what the planners need to act on it. */
public final class RenewalClaim {
    private final String code;
    private final String label;
    private final double score;
    private final double minimum;
    private final double exposure;
    private final int priority;
    private final boolean archived;
    private RenewalClaimStatus status;

    public RenewalClaim(
            String code,
            String label,
            double score,
            double minimum,
            double exposure,
            int priority,
            boolean archived,
            RenewalClaimStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.minimum = minimum;
        this.exposure = exposure;
        this.priority = priority;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getExposure() {
        return exposure;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isArchived() {
        return archived;
    }

    public RenewalClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalClaimStatus status) {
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

    public boolean canMoveTo(RenewalClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == RenewalClaimStatus.DONE || next == RenewalClaimStatus.FAILED;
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
                return next == RenewalClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RenewalClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round(minimum * exposure * 100.0) / 100.0;
    }

    public RenewalClaim copy() {
        return new RenewalClaim(code, label, score, minimum, exposure, priority, archived, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
