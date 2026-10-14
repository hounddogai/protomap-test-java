package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;

/** One withholding slot, with what the planners need to act on it. */
public final class WithholdingSlot {
    private final String code;
    private final String name;
    private int durationMinutes;
    private final double budget;
    private String unit;
    private String country;
    private int updatedAt;
    private final String ownerId;
    private double threshold;
    private WithholdingSlotStatus status;

    public WithholdingSlot(
            String code,
            String name,
            int durationMinutes,
            double budget,
            String unit,
            String country,
            int updatedAt,
            String ownerId,
            double threshold,
            WithholdingSlotStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.budget = budget;
        this.unit = unit;
        this.country = country;
        this.updatedAt = updatedAt;
        this.ownerId = ownerId;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getBudget() {
        return budget;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public WithholdingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingSlotStatus status) {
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

    public boolean canMoveTo(WithholdingSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == WithholdingSlotStatus.REVOKED || next == WithholdingSlotStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "withholding slot", code);
    }

    public double projectedVolume() {
        return Math.round((double) updatedAt * threshold * 100.0) / 100.0;
    }

    public WithholdingSlot copy() {
        return new WithholdingSlot(
                code,
                name,
                durationMinutes,
                budget,
                unit,
                country,
                updatedAt,
                ownerId,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
