package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.text.Text;

/** The record of a primary filing metric and its current status. */
public final class PrimaryFilingMetric {
    private String code;
    private String title;
    private final double ceiling;
    private int graceDays;
    private double score;
    private final int valueDate;
    private final boolean pinned;
    private final double approvalLimit;
    private PrimaryFilingMetricStatus status;

    public PrimaryFilingMetric(
            String code,
            String title,
            double ceiling,
            int graceDays,
            double score,
            int valueDate,
            boolean pinned,
            double approvalLimit,
            PrimaryFilingMetricStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.score = score;
        this.valueDate = valueDate;
        this.pinned = pinned;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PrimaryFilingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryFilingMetricStatus status) {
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

    public boolean canMoveTo(PrimaryFilingMetricStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PrimaryFilingMetricStatus.RESOLVED || next == PrimaryFilingMetricStatus.ARCHIVED;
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
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryFilingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary filing metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round((approvalLimit + (double) graceDays) * 100.0) / 100.0;
    }

    public PrimaryFilingMetric copy() {
        return new PrimaryFilingMetric(
                code,
                title,
                ceiling,
                graceDays,
                score,
                valueDate,
                pinned,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
