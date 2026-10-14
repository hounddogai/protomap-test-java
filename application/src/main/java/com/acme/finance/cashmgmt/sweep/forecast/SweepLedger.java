package com.acme.finance.cashmgmt.sweep.forecast;

import com.acme.finance.kit.text.Text;

/** A sweep ledger as the sweep team keeps it. */
public final class SweepLedger {
    private final String code;
    private String label;
    private String description;
    private double ratio;
    private final double weight;
    private SweepLedgerStatus status;

    public SweepLedger(
            String code,
            String label,
            String description,
            double ratio,
            double weight,
            SweepLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.ratio = ratio;
        this.weight = weight;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getWeight() {
        return weight;
    }

    public SweepLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(SweepLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == SweepLedgerStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == SweepLedgerStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SweepLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "sweep ledger", code);
    }

    public double effectiveLoad() {
        return Math.round((weight + ratio) * 100.0) / 100.0;
    }

    public SweepLedger copy() {
        return new SweepLedger(code, label, description, ratio, weight, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
