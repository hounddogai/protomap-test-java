package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.text.Text;

/** The record of a tiered policy breach score and its current status. */
public final class TieredPolicyBreachScore {
    private final String code;
    private final String name;
    private int version;
    private int endsAt;
    private final boolean active;
    private final int durationMinutes;
    private final String description;
    private TieredPolicyBreachScoreStatus status;

    public TieredPolicyBreachScore(
            String code,
            String name,
            int version,
            int endsAt,
            boolean active,
            int durationMinutes,
            String description,
            TieredPolicyBreachScoreStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.endsAt = endsAt;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getDescription() {
        return description;
    }

    public TieredPolicyBreachScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPolicyBreachScoreStatus status) {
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

    public boolean canMoveTo(TieredPolicyBreachScoreStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredPolicyBreachScoreStatus.REJECTED;
            }
            case APPROVED -> {
                return next == TieredPolicyBreachScoreStatus.REJECTED;
            }
            case REJECTED -> {
                return next == TieredPolicyBreachScoreStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TieredPolicyBreachScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered policy breach score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round(((double) durationMinutes - (double) version) * 100.0) / 100.0;
    }

    public TieredPolicyBreachScore copy() {
        return new TieredPolicyBreachScore(code, name, version, endsAt, active, durationMinutes, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
