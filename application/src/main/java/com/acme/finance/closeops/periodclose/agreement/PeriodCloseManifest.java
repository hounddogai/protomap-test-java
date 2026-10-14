package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a period close manifest and its current status. */
public final class PeriodCloseManifest {
    private final String code;
    private String title;
    private final int quantity;
    private int updatedAt;
    private final double cost;
    private String timezone;
    private String reviewer;
    private PeriodCloseManifestStatus status;

    public PeriodCloseManifest(
            String code,
            String title,
            int quantity,
            int updatedAt,
            double cost,
            String timezone,
            String reviewer,
            PeriodCloseManifestStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.updatedAt = updatedAt;
        this.cost = cost;
        this.timezone = timezone;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getCost() {
        return cost;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public PeriodCloseManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PeriodCloseManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "period close manifest", code);
    }

    public double effectiveValue() {
        return Math.round(((double) updatedAt + (double) quantity) * 100.0) / 100.0;
    }

    public PeriodCloseManifest copy() {
        return new PeriodCloseManifest(code, title, quantity, updatedAt, cost, timezone, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
