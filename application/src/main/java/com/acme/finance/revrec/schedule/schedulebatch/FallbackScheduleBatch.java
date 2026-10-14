package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.text.Text;

/** The record of a fallback schedule batch and its current status. */
public final class FallbackScheduleBatch {
    private final String code;
    private final String title;
    private final int retries;
    private final int tenorDays;
    private final String label;
    private final double ratio;
    private FallbackScheduleBatchStatus status;

    public FallbackScheduleBatch(
            String code,
            String title,
            int retries,
            int tenorDays,
            String label,
            double ratio,
            FallbackScheduleBatchStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.label = label;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public FallbackScheduleBatchStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackScheduleBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackScheduleBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackScheduleBatchStatus.APPROVED || next == FallbackScheduleBatchStatus.REJECTED;
            }
            case APPROVED -> {
                return next == FallbackScheduleBatchStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FallbackScheduleBatchStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackScheduleBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback schedule batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) retries - ratio) * 100.0) / 100.0;
    }

    public FallbackScheduleBatch copy() {
        return new FallbackScheduleBatch(code, title, retries, tenorDays, label, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
