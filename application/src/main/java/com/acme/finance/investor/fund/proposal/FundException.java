package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;

/** One fund exception, with what the planners need to act on it. */
public final class FundException {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final int limit;
    private final String summary;
    private final double threshold;
    private FundExceptionStatus status;

    public FundException(
            String code,
            String label,
            boolean pinned,
            int limit,
            String summary,
            double threshold,
            FundExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.limit = limit;
        this.summary = summary;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getLimit() {
        return limit;
    }

    public String getSummary() {
        return summary;
    }

    public double getThreshold() {
        return threshold;
    }

    public FundExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(FundExceptionStatus status) {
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

    public boolean canMoveTo(FundExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == FundExceptionStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FundExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fund exception", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) limit + threshold) * 100.0) / 100.0;
    }

    public FundException copy() {
        return new FundException(code, label, pinned, limit, summary, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
