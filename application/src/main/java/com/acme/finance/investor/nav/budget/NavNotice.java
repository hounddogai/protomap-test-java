package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.text.Text;

/** A nav notice. Its code is unique within a tenant. */
public final class NavNotice {
    private String code;
    private String label;
    private double ratio;
    private final String costCenter;
    private int expiresAt;
    private final int capacity;
    private String timezone;
    private final double weight;
    private final String phone;
    private final double exposure;
    private NavNoticeStatus status;

    public NavNotice(
            String code,
            String label,
            double ratio,
            String costCenter,
            int expiresAt,
            int capacity,
            String timezone,
            double weight,
            String phone,
            double exposure,
            NavNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.costCenter = costCenter;
        this.expiresAt = expiresAt;
        this.capacity = capacity;
        this.timezone = timezone;
        this.weight = weight;
        this.phone = phone;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getWeight() {
        return weight;
    }

    public String getPhone() {
        return phone;
    }

    public double getExposure() {
        return exposure;
    }

    public NavNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(NavNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == NavNoticeStatus.CLOSED;
            }
            case PENDING -> {
                return next == NavNoticeStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == NavNoticeStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((exposure - weight) * 100.0) / 100.0;
    }

    public NavNotice copy() {
        return new NavNotice(
                code,
                label,
                ratio,
                costCenter,
                expiresAt,
                capacity,
                timezone,
                weight,
                phone,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
