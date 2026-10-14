package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.text.Text;

/** A lenient renewal variance as the renewal team keeps it. */
public final class LenientRenewalVariance {
    private final String code;
    private String title;
    private final String timezone;
    private String region;
    private double weight;
    private LenientRenewalVarianceStatus status;

    public LenientRenewalVariance(
            String code,
            String title,
            String timezone,
            String region,
            double weight,
            LenientRenewalVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.region = region;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LenientRenewalVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRenewalVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientRenewalVarianceStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientRenewalVarianceStatus.RUNNING || next == LenientRenewalVarianceStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientRenewalVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient renewal variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return weight;
    }

    public LenientRenewalVariance copy() {
        return new LenientRenewalVariance(code, title, timezone, region, weight, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
