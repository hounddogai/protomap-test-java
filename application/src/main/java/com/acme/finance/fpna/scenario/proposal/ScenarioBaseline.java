package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.text.Text;

/** A scenario baseline. Its code is unique within a tenant. */
public final class ScenarioBaseline {
    private final String code;
    private String name;
    private final int durationMinutes;
    private final boolean approved;
    private final String costCenter;
    private final double margin;
    private int updatedAt;
    private int attempts;
    private ScenarioBaselineStatus status;

    public ScenarioBaseline(
            String code,
            String name,
            int durationMinutes,
            boolean approved,
            String costCenter,
            double margin,
            int updatedAt,
            int attempts,
            ScenarioBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.approved = approved;
        this.costCenter = costCenter;
        this.margin = margin;
        this.updatedAt = updatedAt;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getMargin() {
        return margin;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public ScenarioBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioBaselineStatus status) {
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

    public boolean canMoveTo(ScenarioBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScenarioBaselineStatus.READY;
            }
            case READY -> {
                return next == ScenarioBaselineStatus.DRAINING || next == ScenarioBaselineStatus.STOPPED;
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

    public void moveTo(ScenarioBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round(margin * (double) updatedAt * 100.0) / 100.0;
    }

    public ScenarioBaseline copy() {
        return new ScenarioBaseline(
                code,
                name,
                durationMinutes,
                approved,
                costCenter,
                margin,
                updatedAt,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
