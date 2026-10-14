package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.text.Text;

/** One renewal milestone, with what the planners need to act on it. */
public final class RenewalMilestone {
    private final String code;
    private final String label;
    private final int retries;
    private final double threshold;
    private final int bookingDate;
    private final boolean active;
    private final String entityCode;
    private RenewalMilestoneStatus status;

    public RenewalMilestone(
            String code,
            String label,
            int retries,
            double threshold,
            int bookingDate,
            boolean active,
            String entityCode,
            RenewalMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.threshold = threshold;
        this.bookingDate = bookingDate;
        this.active = active;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isActive() {
        return active;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public RenewalMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round(((double) retries + threshold) * 100.0) / 100.0;
    }

    public RenewalMilestone copy() {
        return new RenewalMilestone(code, label, retries, threshold, bookingDate, active, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
