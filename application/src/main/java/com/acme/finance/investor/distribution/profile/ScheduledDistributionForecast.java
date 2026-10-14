package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;

/** A scheduled distribution forecast. Its code is unique within a tenant. */
public final class ScheduledDistributionForecast {
    private final String code;
    private final String title;
    private final String notes;
    private final String region;
    private final double amount;
    private final int quantity;
    private final boolean approved;
    private final boolean pinned;
    private final String name;
    private final String summary;
    private ScheduledDistributionForecastStatus status;

    public ScheduledDistributionForecast(
            String code,
            String title,
            String notes,
            String region,
            double amount,
            int quantity,
            boolean approved,
            boolean pinned,
            String name,
            String summary,
            ScheduledDistributionForecastStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.region = region;
        this.amount = amount;
        this.quantity = quantity;
        this.approved = approved;
        this.pinned = pinned;
        this.name = name;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public String getRegion() {
        return region;
    }

    public double getAmount() {
        return amount;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public ScheduledDistributionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledDistributionForecastStatus status) {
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

    public boolean canMoveTo(ScheduledDistributionForecastStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ScheduledDistributionForecastStatus.FAILED;
            }
            case RUNNING -> {
                return next == ScheduledDistributionForecastStatus.DONE;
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

    public void moveTo(ScheduledDistributionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled distribution forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled distribution forecast", code);
    }

    public double effectiveLoad() {
        return Math.round((amount - (double) quantity) * 100.0) / 100.0;
    }

    public ScheduledDistributionForecast copy() {
        return new ScheduledDistributionForecast(
                code,
                title,
                notes,
                region,
                amount,
                quantity,
                approved,
                pinned,
                name,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
