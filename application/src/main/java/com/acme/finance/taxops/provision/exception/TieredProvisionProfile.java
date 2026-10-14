package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.text.Text;

/** One tiered provision profile, with what the planners need to act on it. */
public final class TieredProvisionProfile {
    private final String code;
    private String label;
    private String phone;
    private int updatedAt;
    private int attempts;
    private double fxRate;
    private final String unit;
    private TieredProvisionProfileStatus status;

    public TieredProvisionProfile(
            String code,
            String label,
            String phone,
            int updatedAt,
            int attempts,
            double fxRate,
            String unit,
            TieredProvisionProfileStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.updatedAt = updatedAt;
        this.attempts = attempts;
        this.fxRate = fxRate;
        this.unit = unit;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getUnit() {
        return unit;
    }

    public TieredProvisionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(TieredProvisionProfileStatus status) {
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

    public boolean canMoveTo(TieredProvisionProfileStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TieredProvisionProfileStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == TieredProvisionProfileStatus.PUBLISHED || next == TieredProvisionProfileStatus.RETIRED;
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

    public void moveTo(TieredProvisionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered provision profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round((fxRate + (double) attempts) * 100.0) / 100.0;
    }

    public TieredProvisionProfile copy() {
        return new TieredProvisionProfile(code, label, phone, updatedAt, attempts, fxRate, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
