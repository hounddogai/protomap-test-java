package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.kit.text.Text;

/** A elimination cycle. Its code is unique within a tenant. */
public final class EliminationCycle {
    private final String code;
    private String label;
    private final double exposure;
    private final String source;
    private String externalRef;
    private EliminationCycleStatus status;

    public EliminationCycle(
            String code,
            String label,
            double exposure,
            String source,
            String externalRef,
            EliminationCycleStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.source = source;
        this.externalRef = externalRef;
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

    public double getExposure() {
        return exposure;
    }

    public String getSource() {
        return source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public EliminationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationCycleStatus status) {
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

    public boolean canMoveTo(EliminationCycleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == EliminationCycleStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == EliminationCycleStatus.IN_PROGRESS || next == EliminationCycleStatus.CANCELLED;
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
                return next == EliminationCycleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(EliminationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return exposure;
    }

    public EliminationCycle copy() {
        return new EliminationCycle(code, label, exposure, source, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
