package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;

/** One weighted capital call tier, with what the planners need to act on it. */
public final class WeightedCapitalCallTier {
    private final String code;
    private final String label;
    private final double floorValue;
    private final String phone;
    private int version;
    private final String locale;
    private final String source;
    private WeightedCapitalCallTierStatus status;

    public WeightedCapitalCallTier(
            String code,
            String label,
            double floorValue,
            String phone,
            int version,
            String locale,
            String source,
            WeightedCapitalCallTierStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.phone = phone;
        this.version = version;
        this.locale = locale;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getPhone() {
        return phone;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public String getSource() {
        return source;
    }

    public WeightedCapitalCallTierStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCapitalCallTierStatus status) {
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

    public boolean canMoveTo(WeightedCapitalCallTierStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == WeightedCapitalCallTierStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == WeightedCapitalCallTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedCapitalCallTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted capital call tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedExposure() {
        return Math.round((floorValue - (double) version) * 100.0) / 100.0;
    }

    public WeightedCapitalCallTier copy() {
        return new WeightedCapitalCallTier(code, label, floorValue, phone, version, locale, source, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
