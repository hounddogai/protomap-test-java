package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;

/** One statutory return checkpoint, with what the planners need to act on it. */
public final class StatutoryReturnCheckpoint {
    private String code;
    private String name;
    private final String invoiceRef;
    private final String label;
    private final String notes;
    private final double taxRate;
    private double ceiling;
    private final int quantity;
    private final double principal;
    private int startsAt;
    private StatutoryReturnCheckpointStatus status;

    public StatutoryReturnCheckpoint(
            String code,
            String name,
            String invoiceRef,
            String label,
            String notes,
            double taxRate,
            double ceiling,
            int quantity,
            double principal,
            int startsAt,
            StatutoryReturnCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.label = label;
        this.notes = notes;
        this.taxRate = taxRate;
        this.ceiling = ceiling;
        this.quantity = quantity;
        this.principal = principal;
        this.startsAt = startsAt;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public StatutoryReturnCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnCheckpointStatus status) {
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

    public boolean canMoveTo(StatutoryReturnCheckpointStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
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
                return next == StatutoryReturnCheckpointStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round((taxRate + (double) startsAt) * 100.0) / 100.0;
    }

    public StatutoryReturnCheckpoint copy() {
        return new StatutoryReturnCheckpoint(
                code,
                name,
                invoiceRef,
                label,
                notes,
                taxRate,
                ceiling,
                quantity,
                principal,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
