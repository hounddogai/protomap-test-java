package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.text.Text;

/** A scenario rollup as the scenario team keeps it. */
public final class ScenarioRollup {
    private final String code;
    private String label;
    private final double exposure;
    private int endsAt;
    private final boolean active;
    private ScenarioRollupStatus status;

    public ScenarioRollup(
            String code,
            String label,
            double exposure,
            int endsAt,
            boolean active,
            ScenarioRollupStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.endsAt = endsAt;
        this.active = active;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isActive() {
        return active;
    }

    public ScenarioRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioRollupStatus status) {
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

    public boolean canMoveTo(ScenarioRollupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScenarioRollupStatus.DRAINING || next == ScenarioRollupStatus.STOPPED;
            }
            case READY -> {
                return next == ScenarioRollupStatus.DRAINING || next == ScenarioRollupStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScenarioRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) endsAt - exposure) * 100.0) / 100.0;
    }

    public ScenarioRollup copy() {
        return new ScenarioRollup(code, label, exposure, endsAt, active, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
