package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a fallback nexus schedule and its current status. */
public final class FallbackNexusSchedule {
    private final String code;
    private final String name;
    private final int priority;
    private String invoiceRef;
    private int version;
    private final double interestRate;
    private final String unit;
    private final String description;
    private FallbackNexusScheduleStatus status;

    public FallbackNexusSchedule(
            String code,
            String name,
            int priority,
            String invoiceRef,
            int version,
            double interestRate,
            String unit,
            String description,
            FallbackNexusScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.invoiceRef = invoiceRef;
        this.version = version;
        this.interestRate = interestRate;
        this.unit = unit;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getUnit() {
        return unit;
    }

    public String getDescription() {
        return description;
    }

    public FallbackNexusScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackNexusScheduleStatus status) {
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

    public boolean canMoveTo(FallbackNexusScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackNexusScheduleStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackNexusScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback nexus schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "fallback nexus schedule", code);
    }

    public double weightedTotal() {
        return Math.round(interestRate * (double) version * 100.0) / 100.0;
    }

    public FallbackNexusSchedule copy() {
        return new FallbackNexusSchedule(
                code,
                name,
                priority,
                invoiceRef,
                version,
                interestRate,
                unit,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
