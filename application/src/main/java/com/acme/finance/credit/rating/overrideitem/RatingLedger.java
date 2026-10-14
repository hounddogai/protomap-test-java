package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a rating ledger and its current status. */
public final class RatingLedger {
    private final String code;
    private final String label;
    private final double exposure;
    private final double threshold;
    private final int priority;
    private RatingLedgerStatus status;

    public RatingLedger(
            String code,
            String label,
            double exposure,
            double threshold,
            int priority,
            RatingLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.threshold = threshold;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getPriority() {
        return priority;
    }

    public RatingLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(RatingLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RatingLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RatingLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round((exposure - (double) priority) * 100.0) / 100.0;
    }

    public RatingLedger copy() {
        return new RatingLedger(code, label, exposure, threshold, priority, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
