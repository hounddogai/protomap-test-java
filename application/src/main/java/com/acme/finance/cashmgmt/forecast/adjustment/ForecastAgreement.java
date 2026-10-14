package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A forecast agreement. Its code is unique within a tenant. */
public final class ForecastAgreement {
    private String code;
    private final String label;
    private final double fxRate;
    private final List<String> tags;
    private final double weight;
    private int startsAt;
    private double minimum;
    private final String phone;
    private final boolean active;
    private final int updatedAt;
    private ForecastAgreementStatus status;

    public ForecastAgreement(
            String code,
            String label,
            double fxRate,
            List<String> tags,
            double weight,
            int startsAt,
            double minimum,
            String phone,
            boolean active,
            int updatedAt,
            ForecastAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.tags = tags;
        this.weight = weight;
        this.startsAt = startsAt;
        this.minimum = minimum;
        this.phone = phone;
        this.active = active;
        this.updatedAt = updatedAt;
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

    public double getFxRate() {
        return fxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getWeight() {
        return weight;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public ForecastAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastAgreementStatus status) {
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

    public boolean canMoveTo(ForecastAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ForecastAgreementStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == ForecastAgreementStatus.REOPENED || next == ForecastAgreementStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ForecastAgreementStatus.REOPENED || next == ForecastAgreementStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "forecast agreement", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(fxRate * (double) startsAt * 100.0) / 100.0;
    }

    public ForecastAgreement copy() {
        return new ForecastAgreement(
                code,
                label,
                fxRate,
                tags,
                weight,
                startsAt,
                minimum,
                phone,
                active,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
