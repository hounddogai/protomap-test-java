package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a primary consolidation reservation and its current status. */
public final class PrimaryConsolidationReservation {
    private String code;
    private final String name;
    private final String glAccount;
    private final String fiscalPeriod;
    private final boolean active;
    private final boolean approved;
    private double floorValue;
    private final String source;
    private final double taxRate;
    private PrimaryConsolidationReservationStatus status;

    public PrimaryConsolidationReservation(
            String code,
            String name,
            String glAccount,
            String fiscalPeriod,
            boolean active,
            boolean approved,
            double floorValue,
            String source,
            double taxRate,
            PrimaryConsolidationReservationStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.fiscalPeriod = fiscalPeriod;
        this.active = active;
        this.approved = approved;
        this.floorValue = floorValue;
        this.source = source;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getSource() {
        return source;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public PrimaryConsolidationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryConsolidationReservationStatus status) {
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

    public boolean canMoveTo(PrimaryConsolidationReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PrimaryConsolidationReservationStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == PrimaryConsolidationReservationStatus.IN_PROGRESS || next == PrimaryConsolidationReservationStatus.CANCELLED;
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
                return next == PrimaryConsolidationReservationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryConsolidationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary consolidation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveValue() {
        return Math.round((taxRate + floorValue) * 100.0) / 100.0;
    }

    public PrimaryConsolidationReservation copy() {
        return new PrimaryConsolidationReservation(
                code,
                name,
                glAccount,
                fiscalPeriod,
                active,
                approved,
                floorValue,
                source,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
