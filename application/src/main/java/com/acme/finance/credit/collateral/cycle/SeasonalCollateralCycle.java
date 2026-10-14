package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.text.Text;

/** A seasonal collateral cycle as the collateral team keeps it. */
public final class SeasonalCollateralCycle {
    private String code;
    private String label;
    private final String entityCode;
    private final String description;
    private final double exposure;
    private SeasonalCollateralCycleStatus status;

    public SeasonalCollateralCycle(
            String code,
            String label,
            String entityCode,
            String description,
            double exposure,
            SeasonalCollateralCycleStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.description = description;
        this.exposure = exposure;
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

    public String getEntityCode() {
        return entityCode;
    }

    public String getDescription() {
        return description;
    }

    public double getExposure() {
        return exposure;
    }

    public SeasonalCollateralCycleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCollateralCycleStatus status) {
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

    public boolean canMoveTo(SeasonalCollateralCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalCollateralCycleStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalCollateralCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal collateral cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return exposure;
    }

    public SeasonalCollateralCycle copy() {
        return new SeasonalCollateralCycle(code, label, entityCode, description, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
