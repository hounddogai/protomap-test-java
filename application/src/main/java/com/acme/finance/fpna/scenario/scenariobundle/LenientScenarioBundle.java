package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.text.Text;

/** The record of a lenient scenario bundle and its current status. */
public final class LenientScenarioBundle {
    private final String code;
    private final String name;
    private final double discount;
    private final boolean active;
    private final String notes;
    private int endsAt;
    private LenientScenarioBundleStatus status;

    public LenientScenarioBundle(
            String code,
            String name,
            double discount,
            boolean active,
            String notes,
            int endsAt,
            LenientScenarioBundleStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.active = active;
        this.notes = notes;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isActive() {
        return active;
    }

    public String getNotes() {
        return notes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public LenientScenarioBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientScenarioBundleStatus status) {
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

    public boolean canMoveTo(LenientScenarioBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LenientScenarioBundleStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LenientScenarioBundleStatus.REVOKED || next == LenientScenarioBundleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LenientScenarioBundleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientScenarioBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient scenario bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) endsAt + discount) * 100.0) / 100.0;
    }

    public LenientScenarioBundle copy() {
        return new LenientScenarioBundle(code, name, discount, active, notes, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
