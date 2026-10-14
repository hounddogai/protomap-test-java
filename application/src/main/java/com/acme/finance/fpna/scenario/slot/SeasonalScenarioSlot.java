package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;

/** A seasonal scenario slot as the scenario team keeps it. */
public final class SeasonalScenarioSlot {
    private final String code;
    private final String title;
    private final String description;
    private final double exposure;
    private final String externalRef;
    private final double amount;
    private final String label;
    private final double minimum;
    private final String entityCode;
    private final int windowDays;
    private SeasonalScenarioSlotStatus status;

    public SeasonalScenarioSlot(
            String code,
            String title,
            String description,
            double exposure,
            String externalRef,
            double amount,
            String label,
            double minimum,
            String entityCode,
            int windowDays,
            SeasonalScenarioSlotStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.exposure = exposure;
        this.externalRef = externalRef;
        this.amount = amount;
        this.label = label;
        this.minimum = minimum;
        this.entityCode = entityCode;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getExposure() {
        return exposure;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getAmount() {
        return amount;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public SeasonalScenarioSlotStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalScenarioSlotStatus status) {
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

    public boolean canMoveTo(SeasonalScenarioSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == SeasonalScenarioSlotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == SeasonalScenarioSlotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalScenarioSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal scenario slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) windowDays + amount) * 100.0) / 100.0;
    }

    public SeasonalScenarioSlot copy() {
        return new SeasonalScenarioSlot(
                code,
                title,
                description,
                exposure,
                externalRef,
                amount,
                label,
                minimum,
                entityCode,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
