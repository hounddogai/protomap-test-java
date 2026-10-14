package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.text.Text;

/** The record of a weighted variance bundle and its current status. */
public final class WeightedVarianceBundle {
    private final String code;
    private final String label;
    private double ceiling;
    private String currency;
    private String timezone;
    private double principal;
    private final int durationMinutes;
    private final String title;
    private final String phone;
    private final String name;
    private final String locale;
    private WeightedVarianceBundleStatus status;

    public WeightedVarianceBundle(
            String code,
            String label,
            double ceiling,
            String currency,
            String timezone,
            double principal,
            int durationMinutes,
            String title,
            String phone,
            String name,
            String locale,
            WeightedVarianceBundleStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.currency = currency;
        this.timezone = timezone;
        this.principal = principal;
        this.durationMinutes = durationMinutes;
        this.title = title;
        this.phone = phone;
        this.name = name;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public String getName() {
        return name;
    }

    public String getLocale() {
        return locale;
    }

    public WeightedVarianceBundleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedVarianceBundleStatus status) {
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

    public boolean canMoveTo(WeightedVarianceBundleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == WeightedVarianceBundleStatus.PUBLISHED || next == WeightedVarianceBundleStatus.RETIRED;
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

    public void moveTo(WeightedVarianceBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted variance bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted variance bundle", code);
    }

    public double adjustedTotal() {
        return Math.round((principal + (double) durationMinutes) * 100.0) / 100.0;
    }

    public WeightedVarianceBundle copy() {
        return new WeightedVarianceBundle(
                code,
                label,
                ceiling,
                currency,
                timezone,
                principal,
                durationMinutes,
                title,
                phone,
                name,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
