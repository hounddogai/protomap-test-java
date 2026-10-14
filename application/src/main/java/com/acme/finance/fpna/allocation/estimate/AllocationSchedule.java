package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.text.Text;

/** A allocation schedule as the allocation team keeps it. */
public final class AllocationSchedule {
    private String code;
    private final String label;
    private double ceiling;
    private final double ratio;
    private final String timezone;
    private final int retries;
    private double budget;
    private String counterparty;
    private final double exposure;
    private final double margin;
    private final int graceDays;
    private AllocationScheduleStatus status;

    public AllocationSchedule(
            String code,
            String label,
            double ceiling,
            double ratio,
            String timezone,
            int retries,
            double budget,
            String counterparty,
            double exposure,
            double margin,
            int graceDays,
            AllocationScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.ratio = ratio;
        this.timezone = timezone;
        this.retries = retries;
        this.budget = budget;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.margin = margin;
        this.graceDays = graceDays;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getRetries() {
        return retries;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMargin() {
        return margin;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public AllocationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationScheduleStatus status) {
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

    public boolean canMoveTo(AllocationScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AllocationScheduleStatus.WITHDRAWN;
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
                return next == AllocationScheduleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AllocationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) graceDays + margin) * 100.0) / 100.0;
    }

    public AllocationSchedule copy() {
        return new AllocationSchedule(
                code,
                label,
                ceiling,
                ratio,
                timezone,
                retries,
                budget,
                counterparty,
                exposure,
                margin,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
