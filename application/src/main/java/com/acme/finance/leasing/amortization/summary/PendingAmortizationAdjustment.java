package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.text.Text;

/** The record of a pending amortization adjustment and its current status. */
public final class PendingAmortizationAdjustment {
    private final String code;
    private final String title;
    private final int graceDays;
    private int updatedAt;
    private final int startsAt;
    private final int limit;
    private PendingAmortizationAdjustmentStatus status;

    public PendingAmortizationAdjustment(
            String code,
            String title,
            int graceDays,
            int updatedAt,
            int startsAt,
            int limit,
            PendingAmortizationAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.updatedAt = updatedAt;
        this.startsAt = startsAt;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public PendingAmortizationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAmortizationAdjustmentStatus status) {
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

    public boolean canMoveTo(PendingAmortizationAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PendingAmortizationAdjustmentStatus.COMPLETED || next == PendingAmortizationAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingAmortizationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending amortization adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending amortization adjustment", code);
    }

    public double effectiveValue() {
        return Math.round(((double) graceDays + (double) startsAt) * 100.0) / 100.0;
    }

    public PendingAmortizationAdjustment copy() {
        return new PendingAmortizationAdjustment(code, title, graceDays, updatedAt, startsAt, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
