package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;

/** A capital call checkpoint. Its code is unique within a tenant. */
public final class CapitalCallCheckpoint {
    private final String code;
    private String label;
    private String name;
    private double fxRate;
    private final boolean visible;
    private CapitalCallCheckpointStatus status;

    public CapitalCallCheckpoint(
            String code,
            String label,
            String name,
            double fxRate,
            boolean visible,
            CapitalCallCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.fxRate = fxRate;
        this.visible = visible;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public boolean isVisible() {
        return visible;
    }

    public CapitalCallCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallCheckpointStatus status) {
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

    public boolean canMoveTo(CapitalCallCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CapitalCallCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return fxRate;
    }

    public CapitalCallCheckpoint copy() {
        return new CapitalCallCheckpoint(code, label, name, fxRate, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
