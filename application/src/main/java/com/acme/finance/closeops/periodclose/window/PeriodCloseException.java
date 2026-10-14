package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;

/** The record of a period close exception and its current status. */
public final class PeriodCloseException {
    private final String code;
    private final String title;
    private final int tenorDays;
    private final int attempts;
    private final int windowDays;
    private final int graceDays;
    private final String category;
    private final String costCenter;
    private PeriodCloseExceptionStatus status;

    public PeriodCloseException(
            String code,
            String title,
            int tenorDays,
            int attempts,
            int windowDays,
            int graceDays,
            String category,
            String costCenter,
            PeriodCloseExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.attempts = attempts;
        this.windowDays = windowDays;
        this.graceDays = graceDays;
        this.category = category;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCategory() {
        return category;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public PeriodCloseExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseExceptionStatus status) {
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

    public boolean canMoveTo(PeriodCloseExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PeriodCloseExceptionStatus.READY || next == PeriodCloseExceptionStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PeriodCloseExceptionStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round(((double) attempts + (double) tenorDays) * 100.0) / 100.0;
    }

    public PeriodCloseException copy() {
        return new PeriodCloseException(
                code,
                title,
                tenorDays,
                attempts,
                windowDays,
                graceDays,
                category,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
