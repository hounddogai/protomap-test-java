package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.text.Text;

/** A capped elimination checkpoint as the elimination team keeps it. */
public final class CappedEliminationCheckpoint {
    private final String code;
    private String label;
    private final String counterparty;
    private String invoiceRef;
    private double exposure;
    private final String description;
    private CappedEliminationCheckpointStatus status;

    public CappedEliminationCheckpoint(
            String code,
            String label,
            String counterparty,
            String invoiceRef,
            double exposure,
            String description,
            CappedEliminationCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.invoiceRef = invoiceRef;
        this.exposure = exposure;
        this.description = description;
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

    public String getCounterparty() {
        return counterparty;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getDescription() {
        return description;
    }

    public CappedEliminationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CappedEliminationCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedEliminationCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CappedEliminationCheckpointStatus.PUBLISHED || next == CappedEliminationCheckpointStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedEliminationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped elimination checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped elimination checkpoint", code);
    }

    public double measuredValue() {
        return exposure;
    }

    public CappedEliminationCheckpoint copy() {
        return new CappedEliminationCheckpoint(code, label, counterparty, invoiceRef, exposure, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
