package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;

/** A distribution assignment. Its code is unique within a tenant. */
public final class DistributionAssignment {
    private final String code;
    private final String name;
    private final String summary;
    private final int attempts;
    private final double maximum;
    private final boolean visible;
    private final double rate;
    private final int graceDays;
    private final String invoiceRef;
    private final String reviewer;
    private final boolean active;
    private DistributionAssignmentStatus status;

    public DistributionAssignment(
            String code,
            String name,
            String summary,
            int attempts,
            double maximum,
            boolean visible,
            double rate,
            int graceDays,
            String invoiceRef,
            String reviewer,
            boolean active,
            DistributionAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.attempts = attempts;
        this.maximum = maximum;
        this.visible = visible;
        this.rate = rate;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getRate() {
        return rate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public DistributionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionAssignmentStatus status) {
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

    public boolean canMoveTo(DistributionAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == DistributionAssignmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((maximum - (double) attempts) * 100.0) / 100.0;
    }

    public DistributionAssignment copy() {
        return new DistributionAssignment(
                code,
                name,
                summary,
                attempts,
                maximum,
                visible,
                rate,
                graceDays,
                invoiceRef,
                reviewer,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
