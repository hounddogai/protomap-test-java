package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.text.Text;

/** A deferral bundle. Its code is unique within a tenant. */
public final class DeferralBundle {
    private String code;
    private final String label;
    private final String country;
    private String timezone;
    private final String fiscalPeriod;
    private final double approvalLimit;
    private int expiresAt;
    private final String title;
    private final double fxRate;
    private DeferralBundleStatus status;

    public DeferralBundle(
            String code,
            String label,
            String country,
            String timezone,
            String fiscalPeriod,
            double approvalLimit,
            int expiresAt,
            String title,
            double fxRate,
            DeferralBundleStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.timezone = timezone;
        this.fiscalPeriod = fiscalPeriod;
        this.approvalLimit = approvalLimit;
        this.expiresAt = expiresAt;
        this.title = title;
        this.fxRate = fxRate;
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

    public String getCountry() {
        return country;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public DeferralBundleStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralBundleStatus status) {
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

    public boolean canMoveTo(DeferralBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DeferralBundleStatus.ACTIVE || next == DeferralBundleStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == DeferralBundleStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == DeferralBundleStatus.CLOSED;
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

    public void moveTo(DeferralBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedExposure() {
        return Math.round((fxRate - approvalLimit) * 100.0) / 100.0;
    }

    public DeferralBundle copy() {
        return new DeferralBundle(
                code,
                label,
                country,
                timezone,
                fiscalPeriod,
                approvalLimit,
                expiresAt,
                title,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
