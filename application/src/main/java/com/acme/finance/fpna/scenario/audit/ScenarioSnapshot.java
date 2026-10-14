package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.text.Text;

/** One scenario snapshot, with what the planners need to act on it. */
public final class ScenarioSnapshot {
    private final String code;
    private String label;
    private String currency;
    private String description;
    private final double ratio;
    private final int windowDays;
    private final double floorValue;
    private final String unit;
    private final double threshold;
    private ScenarioSnapshotStatus status;

    public ScenarioSnapshot(
            String code,
            String label,
            String currency,
            String description,
            double ratio,
            int windowDays,
            double floorValue,
            String unit,
            double threshold,
            ScenarioSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.description = description;
        this.ratio = ratio;
        this.windowDays = windowDays;
        this.floorValue = floorValue;
        this.unit = unit;
        this.threshold = threshold;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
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

    public int getWindowDays() {
        return windowDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getUnit() {
        return unit;
    }

    public double getThreshold() {
        return threshold;
    }

    public ScenarioSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioSnapshotStatus status) {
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

    public boolean canMoveTo(ScenarioSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScenarioSnapshotStatus.REJECTED || next == ScenarioSnapshotStatus.WITHDRAWN;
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

    public void moveTo(ScenarioSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round(threshold * (double) windowDays * 100.0) / 100.0;
    }

    public ScenarioSnapshot copy() {
        return new ScenarioSnapshot(
                code,
                label,
                currency,
                description,
                ratio,
                windowDays,
                floorValue,
                unit,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
