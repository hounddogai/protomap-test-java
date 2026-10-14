package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a schedule allocation and its current status. */
public final class ScheduleAllocation {
    private final String code;
    private String label;
    private final String segment;
    private double discount;
    private String country;
    private final String summary;
    private final String invoiceRef;
    private final double fxRate;
    private final String reviewer;
    private final double budget;
    private ScheduleAllocationStatus status;

    public ScheduleAllocation(
            String code,
            String label,
            String segment,
            double discount,
            String country,
            String summary,
            String invoiceRef,
            double fxRate,
            String reviewer,
            double budget,
            ScheduleAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.discount = discount;
        this.country = country;
        this.summary = summary;
        this.invoiceRef = invoiceRef;
        this.fxRate = fxRate;
        this.reviewer = reviewer;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSegment() {
        return segment;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSummary() {
        return summary;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getBudget() {
        return budget;
    }

    public ScheduleAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleAllocationStatus status) {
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

    public boolean canMoveTo(ScheduleAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScheduleAllocationStatus.REJECTED || next == ScheduleAllocationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ScheduleAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduleAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "schedule allocation", code);
    }

    public double effectiveValue() {
        return Math.round((discount - budget) * 100.0) / 100.0;
    }

    public ScheduleAllocation copy() {
        return new ScheduleAllocation(
                code,
                label,
                segment,
                discount,
                country,
                summary,
                invoiceRef,
                fxRate,
                reviewer,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
