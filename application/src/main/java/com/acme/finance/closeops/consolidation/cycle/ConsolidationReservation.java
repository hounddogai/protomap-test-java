package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;

/** A consolidation reservation as the consolidation team keeps it. */
public final class ConsolidationReservation {
    private final String code;
    private final String label;
    private final int retries;
    private String notes;
    private final double margin;
    private String counterparty;
    private final boolean visible;
    private ConsolidationReservationStatus status;

    public ConsolidationReservation(
            String code,
            String label,
            int retries,
            String notes,
            double margin,
            String counterparty,
            boolean visible,
            ConsolidationReservationStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.notes = notes;
        this.margin = margin;
        this.counterparty = counterparty;
        this.visible = visible;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getMargin() {
        return margin;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public boolean isVisible() {
        return visible;
    }

    public ConsolidationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationReservationStatus status) {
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

    public boolean canMoveTo(ConsolidationReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ConsolidationReservationStatus.WITHDRAWN;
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

    public void moveTo(ConsolidationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "consolidation reservation", code);
    }

    public double effectiveLoad() {
        return Math.round((margin + (double) retries) * 100.0) / 100.0;
    }

    public ConsolidationReservation copy() {
        return new ConsolidationReservation(code, label, retries, notes, margin, counterparty, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
