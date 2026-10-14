package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;

/** One deferral preference, with what the planners need to act on it. */
public final class DeferralPreference {
    private String code;
    private String label;
    private final double exposure;
    private String counterparty;
    private double ceiling;
    private final String locale;
    private final int durationMinutes;
    private final double fxRate;
    private DeferralPreferenceStatus status;

    public DeferralPreference(
            String code,
            String label,
            double exposure,
            String counterparty,
            double ceiling,
            String locale,
            int durationMinutes,
            double fxRate,
            DeferralPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.counterparty = counterparty;
        this.ceiling = ceiling;
        this.locale = locale;
        this.durationMinutes = durationMinutes;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getLocale() {
        return locale;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public DeferralPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralPreferenceStatus status) {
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

    public boolean canMoveTo(DeferralPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DeferralPreferenceStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DeferralPreferenceStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == DeferralPreferenceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DeferralPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round(exposure * ceiling * 100.0) / 100.0;
    }

    public DeferralPreference copy() {
        return new DeferralPreference(
                code,
                label,
                exposure,
                counterparty,
                ceiling,
                locale,
                durationMinutes,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
