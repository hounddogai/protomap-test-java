package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.text.Text;

/** A primary consolidation profile. Its code is unique within a tenant. */
public final class PrimaryConsolidationProfile {
    private final String code;
    private final String title;
    private final double fxRate;
    private final double floorValue;
    private final String country;
    private final double minimum;
    private PrimaryConsolidationProfileStatus status;

    public PrimaryConsolidationProfile(
            String code,
            String title,
            double fxRate,
            double floorValue,
            String country,
            double minimum,
            PrimaryConsolidationProfileStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.floorValue = floorValue;
        this.country = country;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCountry() {
        return country;
    }

    public double getMinimum() {
        return minimum;
    }

    public PrimaryConsolidationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryConsolidationProfileStatus status) {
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

    public boolean canMoveTo(PrimaryConsolidationProfileStatus next) {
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
                return next == PrimaryConsolidationProfileStatus.RESOLVED || next == PrimaryConsolidationProfileStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PrimaryConsolidationProfileStatus.REOPENED || next == PrimaryConsolidationProfileStatus.ARCHIVED;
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

    public void moveTo(PrimaryConsolidationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary consolidation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary consolidation profile", code);
    }

    public double weightedLoad() {
        return Math.round((fxRate + minimum) * 100.0) / 100.0;
    }

    public PrimaryConsolidationProfile copy() {
        return new PrimaryConsolidationProfile(code, title, fxRate, floorValue, country, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
