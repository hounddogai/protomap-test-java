package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.text.Text;

/** A filing budget as the filing team keeps it. */
public final class FilingBudget {
    private final String code;
    private final String label;
    private int createdAt;
    private final double taxRate;
    private final double margin;
    private final int bookingDate;
    private final boolean visible;
    private final boolean pinned;
    private FilingBudgetStatus status;

    public FilingBudget(
            String code,
            String label,
            int createdAt,
            double taxRate,
            double margin,
            int bookingDate,
            boolean visible,
            boolean pinned,
            FilingBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.taxRate = taxRate;
        this.margin = margin;
        this.bookingDate = bookingDate;
        this.visible = visible;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getMargin() {
        return margin;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isPinned() {
        return pinned;
    }

    public FilingBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBudgetStatus status) {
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

    public boolean canMoveTo(FilingBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FilingBudgetStatus.EXPIRED;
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

    public void moveTo(FilingBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "filing budget", code);
    }

    public double projectedVolume() {
        return Math.round((margin + (double) createdAt) * 100.0) / 100.0;
    }

    public FilingBudget copy() {
        return new FilingBudget(code, label, createdAt, taxRate, margin, bookingDate, visible, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
