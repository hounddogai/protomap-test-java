package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;

/** A schedule bundle as the schedule team keeps it. */
public final class ScheduleBundle {
    private final String code;
    private final String title;
    private final int quantity;
    private final String reviewer;
    private final String source;
    private final boolean archived;
    private final double amount;
    private final boolean approved;
    private final double interestRate;
    private final String externalRef;
    private ScheduleBundleStatus status;

    public ScheduleBundle(
            String code,
            String title,
            int quantity,
            String reviewer,
            String source,
            boolean archived,
            double amount,
            boolean approved,
            double interestRate,
            String externalRef,
            ScheduleBundleStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.reviewer = reviewer;
        this.source = source;
        this.archived = archived;
        this.amount = amount;
        this.approved = approved;
        this.interestRate = interestRate;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSource() {
        return source;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public ScheduleBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduleBundleStatus.VALIDATED || next == ScheduleBundleStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduleBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round(amount * interestRate * 100.0) / 100.0;
    }

    public ScheduleBundle copy() {
        return new ScheduleBundle(
                code,
                title,
                quantity,
                reviewer,
                source,
                archived,
                amount,
                approved,
                interestRate,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
