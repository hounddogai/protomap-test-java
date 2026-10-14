package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.text.Text;

/** A primary elimination cycle as the elimination team keeps it. */
public final class PrimaryEliminationCycle {
    private final String code;
    private String label;
    private String description;
    private String entityCode;
    private int startsAt;
    private final String ledgerCode;
    private final int durationMinutes;
    private final String notes;
    private final String invoiceRef;
    private double fxRate;
    private final String glAccount;
    private PrimaryEliminationCycleStatus status;

    public PrimaryEliminationCycle(
            String code,
            String label,
            String description,
            String entityCode,
            int startsAt,
            String ledgerCode,
            int durationMinutes,
            String notes,
            String invoiceRef,
            double fxRate,
            String glAccount,
            PrimaryEliminationCycleStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.entityCode = entityCode;
        this.startsAt = startsAt;
        this.ledgerCode = ledgerCode;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.invoiceRef = invoiceRef;
        this.fxRate = fxRate;
        this.glAccount = glAccount;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PrimaryEliminationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryEliminationCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryEliminationCycleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryEliminationCycleStatus.READY || next == PrimaryEliminationCycleStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryEliminationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary elimination cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedExposure() {
        return Math.round(fxRate * (double) startsAt * 100.0) / 100.0;
    }

    public PrimaryEliminationCycle copy() {
        return new PrimaryEliminationCycle(
                code,
                label,
                description,
                entityCode,
                startsAt,
                ledgerCode,
                durationMinutes,
                notes,
                invoiceRef,
                fxRate,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
