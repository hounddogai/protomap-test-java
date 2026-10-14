package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.text.Text;

/** A legacy exposure threshold as the exposure team keeps it. */
public final class LegacyExposureThreshold {
    private final String code;
    private String name;
    private String ownerId;
    private final String phone;
    private final int windowDays;
    private final double discount;
    private int updatedAt;
    private int durationMinutes;
    private final String contactEmail;
    private LegacyExposureThresholdStatus status;

    public LegacyExposureThreshold(
            String code,
            String name,
            String ownerId,
            String phone,
            int windowDays,
            double discount,
            int updatedAt,
            int durationMinutes,
            String contactEmail,
            LegacyExposureThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.phone = phone;
        this.windowDays = windowDays;
        this.discount = discount;
        this.updatedAt = updatedAt;
        this.durationMinutes = durationMinutes;
        this.contactEmail = contactEmail;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getPhone() {
        return phone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getDiscount() {
        return discount;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public LegacyExposureThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyExposureThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyExposureThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LegacyExposureThresholdStatus.IN_PROGRESS || next == LegacyExposureThresholdStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == LegacyExposureThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyExposureThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy exposure threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round(((double) durationMinutes - (double) windowDays) * 100.0) / 100.0;
    }

    public LegacyExposureThreshold copy() {
        return new LegacyExposureThreshold(
                code,
                name,
                ownerId,
                phone,
                windowDays,
                discount,
                updatedAt,
                durationMinutes,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
