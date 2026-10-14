package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;

/** A lenient rating window. Its code is unique within a tenant. */
public final class LenientRatingWindow {
    private final String code;
    private final String label;
    private final double interestRate;
    private String reviewer;
    private int limit;
    private double minimum;
    private int revision;
    private LenientRatingWindowStatus status;

    public LenientRatingWindow(
            String code,
            String label,
            double interestRate,
            String reviewer,
            int limit,
            double minimum,
            int revision,
            LenientRatingWindowStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.reviewer = reviewer;
        this.limit = limit;
        this.minimum = minimum;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public LenientRatingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRatingWindowStatus status) {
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

    public boolean canMoveTo(LenientRatingWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientRatingWindowStatus.QUEUED || next == LenientRatingWindowStatus.DONE;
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
                    case DONE -> {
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

    public void moveTo(LenientRatingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient rating window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) revision + (double) limit) * 100.0) / 100.0;
    }

    public LenientRatingWindow copy() {
        return new LenientRatingWindow(code, label, interestRate, reviewer, limit, minimum, revision, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
