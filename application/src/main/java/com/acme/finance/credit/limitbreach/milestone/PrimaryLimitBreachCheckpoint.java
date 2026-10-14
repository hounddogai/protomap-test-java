package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.text.Text;

/** A primary limit breach checkpoint as the limit breach team keeps it. */
public final class PrimaryLimitBreachCheckpoint {
    private String code;
    private String label;
    private double taxRate;
    private int graceDays;
    private final boolean approved;
    private PrimaryLimitBreachCheckpointStatus status;

    public PrimaryLimitBreachCheckpoint(
            String code,
            String label,
            double taxRate,
            int graceDays,
            boolean approved,
            PrimaryLimitBreachCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.graceDays = graceDays;
        this.approved = approved;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public PrimaryLimitBreachCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryLimitBreachCheckpointStatus status) {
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

    public boolean canMoveTo(PrimaryLimitBreachCheckpointStatus next) {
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
                return next == PrimaryLimitBreachCheckpointStatus.DRAINING || next == PrimaryLimitBreachCheckpointStatus.STOPPED;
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

    public void moveTo(PrimaryLimitBreachCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary limit breach checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary limit breach checkpoint", code);
    }

    public double weightedLoad() {
        return Math.round(((double) graceDays - taxRate) * 100.0) / 100.0;
    }

    public PrimaryLimitBreachCheckpoint copy() {
        return new PrimaryLimitBreachCheckpoint(code, label, taxRate, graceDays, approved, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
