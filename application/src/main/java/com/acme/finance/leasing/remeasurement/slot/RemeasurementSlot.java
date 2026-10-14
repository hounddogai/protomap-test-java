package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.text.Text;

/** One remeasurement slot, with what the planners need to act on it. */
public final class RemeasurementSlot {
    private final String code;
    private final String name;
    private final String glAccount;
    private final String phone;
    private final String description;
    private int durationMinutes;
    private final String category;
    private int startsAt;
    private double exposure;
    private RemeasurementSlotStatus status;

    public RemeasurementSlot(
            String code,
            String name,
            String glAccount,
            String phone,
            String description,
            int durationMinutes,
            String category,
            int startsAt,
            double exposure,
            RemeasurementSlotStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.phone = phone;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.category = category;
        this.startsAt = startsAt;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getCategory() {
        return category;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public RemeasurementSlotStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementSlotStatus status) {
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

    public boolean canMoveTo(RemeasurementSlotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RemeasurementSlotStatus.DRAINING;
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

    public void moveTo(RemeasurementSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "remeasurement slot", code);
    }

    public double weightedVolume() {
        return Math.round((exposure - (double) durationMinutes) * 100.0) / 100.0;
    }

    public RemeasurementSlot copy() {
        return new RemeasurementSlot(
                code,
                name,
                glAccount,
                phone,
                description,
                durationMinutes,
                category,
                startsAt,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
