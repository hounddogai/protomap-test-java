package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.text.Text;

/** One seasonal standalone price window, with what the planners need to act on it. */
public final class SeasonalStandalonePriceWindow {
    private final String code;
    private final String title;
    private final double minimum;
    private final String label;
    private final boolean visible;
    private final int graceDays;
    private final int attempts;
    private final double approvalLimit;
    private final int durationMinutes;
    private final double amount;
    private final int priority;
    private SeasonalStandalonePriceWindowStatus status;

    public SeasonalStandalonePriceWindow(
            String code,
            String title,
            double minimum,
            String label,
            boolean visible,
            int graceDays,
            int attempts,
            double approvalLimit,
            int durationMinutes,
            double amount,
            int priority,
            SeasonalStandalonePriceWindowStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.label = label;
        this.visible = visible;
        this.graceDays = graceDays;
        this.attempts = attempts;
        this.approvalLimit = approvalLimit;
        this.durationMinutes = durationMinutes;
        this.amount = amount;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getAmount() {
        return amount;
    }

    public int getPriority() {
        return priority;
    }

    public SeasonalStandalonePriceWindowStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalStandalonePriceWindowStatus status) {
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

    public boolean canMoveTo(SeasonalStandalonePriceWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SeasonalStandalonePriceWindowStatus.STOPPED;
            }
            case READY -> {
                return next == SeasonalStandalonePriceWindowStatus.DRAINING || next == SeasonalStandalonePriceWindowStatus.STOPPED;
            }
            case DRAINING -> {
                return next == SeasonalStandalonePriceWindowStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalStandalonePriceWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal standalone price window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal standalone price window", code);
    }

    public double effectiveTotal() {
        return Math.round((double) durationMinutes * minimum * 100.0) / 100.0;
    }

    public SeasonalStandalonePriceWindow copy() {
        return new SeasonalStandalonePriceWindow(
                code,
                title,
                minimum,
                label,
                visible,
                graceDays,
                attempts,
                approvalLimit,
                durationMinutes,
                amount,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
