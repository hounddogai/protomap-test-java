package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.text.Text;

/** The record of a amortization schedule and its current status. */
public final class AmortizationSchedule {
    private final String code;
    private final String title;
    private final double interestRate;
    private final boolean approved;
    private final String segment;
    private final double fxRate;
    private final int capacity;
    private final String invoiceRef;
    private final boolean archived;
    private final String name;
    private AmortizationScheduleStatus status;

    public AmortizationSchedule(
            String code,
            String title,
            double interestRate,
            boolean approved,
            String segment,
            double fxRate,
            int capacity,
            String invoiceRef,
            boolean archived,
            String name,
            AmortizationScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.approved = approved;
        this.segment = segment;
        this.fxRate = fxRate;
        this.capacity = capacity;
        this.invoiceRef = invoiceRef;
        this.archived = archived;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSegment() {
        return segment;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getName() {
        return name;
    }

    public AmortizationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationScheduleStatus status) {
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

    public boolean canMoveTo(AmortizationScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AmortizationScheduleStatus.SCHEDULED || next == AmortizationScheduleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == AmortizationScheduleStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == AmortizationScheduleStatus.COMPLETED || next == AmortizationScheduleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AmortizationScheduleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round((double) capacity * interestRate * 100.0) / 100.0;
    }

    public AmortizationSchedule copy() {
        return new AmortizationSchedule(
                code,
                title,
                interestRate,
                approved,
                segment,
                fxRate,
                capacity,
                invoiceRef,
                archived,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
