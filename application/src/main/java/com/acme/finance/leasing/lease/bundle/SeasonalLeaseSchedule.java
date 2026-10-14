package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.text.Text;

/** One seasonal lease schedule, with what the planners need to act on it. */
public final class SeasonalLeaseSchedule {
    private String code;
    private final String label;
    private double rate;
    private final String reviewer;
    private final boolean approved;
    private int retries;
    private final int graceDays;
    private String counterparty;
    private final double principal;
    private SeasonalLeaseScheduleStatus status;

    public SeasonalLeaseSchedule(
            String code,
            String label,
            double rate,
            String reviewer,
            boolean approved,
            int retries,
            int graceDays,
            String counterparty,
            double principal,
            SeasonalLeaseScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.reviewer = reviewer;
        this.approved = approved;
        this.retries = retries;
        this.graceDays = graceDays;
        this.counterparty = counterparty;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getPrincipal() {
        return principal;
    }

    public SeasonalLeaseScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLeaseScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalLeaseScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SeasonalLeaseScheduleStatus.SCHEDULED || next == SeasonalLeaseScheduleStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == SeasonalLeaseScheduleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalLeaseScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal lease schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round(principal * (double) graceDays * 100.0) / 100.0;
    }

    public SeasonalLeaseSchedule copy() {
        return new SeasonalLeaseSchedule(
                code,
                label,
                rate,
                reviewer,
                approved,
                retries,
                graceDays,
                counterparty,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
