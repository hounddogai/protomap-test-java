package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a forecast quota and its current status. */
public final class ForecastQuota {
    private String code;
    private String title;
    private String locale;
    private final double approvalLimit;
    private final boolean visible;
    private final boolean archived;
    private final String region;
    private final double floorValue;
    private ForecastQuotaStatus status;

    public ForecastQuota(
            String code,
            String title,
            String locale,
            double approvalLimit,
            boolean visible,
            boolean archived,
            String region,
            double floorValue,
            ForecastQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.approvalLimit = approvalLimit;
        this.visible = visible;
        this.archived = archived;
        this.region = region;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getRegion() {
        return region;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ForecastQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastQuotaStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ForecastQuotaStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ForecastQuotaStatus.RESOLVED || next == ForecastQuotaStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ForecastQuotaStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ForecastQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "forecast quota", code);
    }

    public double adjustedExposure() {
        return Math.round((floorValue + approvalLimit) * 100.0) / 100.0;
    }

    public ForecastQuota copy() {
        return new ForecastQuota(code, title, locale, approvalLimit, visible, archived, region, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
