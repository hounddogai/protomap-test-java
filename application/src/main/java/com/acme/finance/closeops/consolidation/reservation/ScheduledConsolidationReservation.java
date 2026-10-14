package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;

/** A scheduled consolidation reservation. Its code is unique within a tenant. */
public final class ScheduledConsolidationReservation {
    private String code;
    private final String label;
    private final String ledgerCode;
    private final double fxRate;
    private String costCenter;
    private ScheduledConsolidationReservationStatus status;

    public ScheduledConsolidationReservation(
            String code,
            String label,
            String ledgerCode,
            double fxRate,
            String costCenter,
            ScheduledConsolidationReservationStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.fxRate = fxRate;
        this.costCenter = costCenter;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public ScheduledConsolidationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledConsolidationReservationStatus status) {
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

    public boolean canMoveTo(ScheduledConsolidationReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ScheduledConsolidationReservationStatus.COMPLETED || next == ScheduledConsolidationReservationStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ScheduledConsolidationReservationStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledConsolidationReservationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledConsolidationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled consolidation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return fxRate;
    }

    public ScheduledConsolidationReservation copy() {
        return new ScheduledConsolidationReservation(code, label, ledgerCode, fxRate, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
