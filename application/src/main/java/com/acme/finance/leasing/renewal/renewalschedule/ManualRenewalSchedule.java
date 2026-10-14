package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;

/** A manual renewal schedule. Its code is unique within a tenant. */
public final class ManualRenewalSchedule {
    private String code;
    private final String label;
    private final int priority;
    private double margin;
    private final int attempts;
    private double fxRate;
    private String locale;
    private final double weight;
    private String externalRef;
    private ManualRenewalScheduleStatus status;

    public ManualRenewalSchedule(
            String code,
            String label,
            int priority,
            double margin,
            int attempts,
            double fxRate,
            String locale,
            double weight,
            String externalRef,
            ManualRenewalScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.margin = margin;
        this.attempts = attempts;
        this.fxRate = fxRate;
        this.locale = locale;
        this.weight = weight;
        this.externalRef = externalRef;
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

    public int getPriority() {
        return priority;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getWeight() {
        return weight;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public ManualRenewalScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRenewalScheduleStatus status) {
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

    public boolean canMoveTo(ManualRenewalScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ManualRenewalScheduleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ManualRenewalScheduleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualRenewalScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual renewal schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual renewal schedule", code);
    }

    public double effectiveLoad() {
        return Math.round((margin - fxRate) * 100.0) / 100.0;
    }

    public ManualRenewalSchedule copy() {
        return new ManualRenewalSchedule(
                code,
                label,
                priority,
                margin,
                attempts,
                fxRate,
                locale,
                weight,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
