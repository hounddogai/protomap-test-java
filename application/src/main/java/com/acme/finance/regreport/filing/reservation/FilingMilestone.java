package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.text.Text;

/** A filing milestone. Its code is unique within a tenant. */
public final class FilingMilestone {
    private final String code;
    private final String title;
    private final double principal;
    private final int quantity;
    private final String timezone;
    private final double fxRate;
    private final String reviewer;
    private final int valueDate;
    private FilingMilestoneStatus status;

    public FilingMilestone(
            String code,
            String title,
            double principal,
            int quantity,
            String timezone,
            double fxRate,
            String reviewer,
            int valueDate,
            FilingMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.quantity = quantity;
        this.timezone = timezone;
        this.fxRate = fxRate;
        this.reviewer = reviewer;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getValueDate() {
        return valueDate;
    }

    public FilingMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(FilingMilestoneStatus status) {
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

    public boolean canMoveTo(FilingMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FilingMilestoneStatus.REVOKED || next == FilingMilestoneStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FilingMilestoneStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FilingMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) quantity - fxRate) * 100.0) / 100.0;
    }

    public FilingMilestone copy() {
        return new FilingMilestone(code, title, principal, quantity, timezone, fxRate, reviewer, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
