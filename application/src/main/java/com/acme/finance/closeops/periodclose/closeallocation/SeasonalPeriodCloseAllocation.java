package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.text.Text;

/** A seasonal period close allocation as the period close team keeps it. */
public final class SeasonalPeriodCloseAllocation {
    private final String code;
    private final String title;
    private final String unit;
    private final int attempts;
    private final String category;
    private int expiresAt;
    private final boolean pinned;
    private SeasonalPeriodCloseAllocationStatus status;

    public SeasonalPeriodCloseAllocation(
            String code,
            String title,
            String unit,
            int attempts,
            String category,
            int expiresAt,
            boolean pinned,
            SeasonalPeriodCloseAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.attempts = attempts;
        this.category = category;
        this.expiresAt = expiresAt;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCategory() {
        return category;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SeasonalPeriodCloseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPeriodCloseAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalPeriodCloseAllocationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SeasonalPeriodCloseAllocationStatus.GRANTED || next == SeasonalPeriodCloseAllocationStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == SeasonalPeriodCloseAllocationStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPeriodCloseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal period close allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round((double) expiresAt * (double) attempts * 100.0) / 100.0;
    }

    public SeasonalPeriodCloseAllocation copy() {
        return new SeasonalPeriodCloseAllocation(code, title, unit, attempts, category, expiresAt, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
