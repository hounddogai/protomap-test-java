package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a statutory return reservation and its current status. */
public final class StatutoryReturnReservation {
    private final String code;
    private final String title;
    private final String name;
    private final String externalRef;
    private final String unit;
    private int revision;
    private final double maximum;
    private final String invoiceRef;
    private final double principal;
    private final double cost;
    private StatutoryReturnReservationStatus status;

    public StatutoryReturnReservation(
            String code,
            String title,
            String name,
            String externalRef,
            String unit,
            int revision,
            double maximum,
            String invoiceRef,
            double principal,
            double cost,
            StatutoryReturnReservationStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.externalRef = externalRef;
        this.unit = unit;
        this.revision = revision;
        this.maximum = maximum;
        this.invoiceRef = invoiceRef;
        this.principal = principal;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getUnit() {
        return unit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getCost() {
        return cost;
    }

    public StatutoryReturnReservationStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnReservationStatus status) {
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

    public boolean canMoveTo(StatutoryReturnReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StatutoryReturnReservationStatus.APPROVED || next == StatutoryReturnReservationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == StatutoryReturnReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) revision + principal) * 100.0) / 100.0;
    }

    public StatutoryReturnReservation copy() {
        return new StatutoryReturnReservation(
                code,
                title,
                name,
                externalRef,
                unit,
                revision,
                maximum,
                invoiceRef,
                principal,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
