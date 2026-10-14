package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a tiered fund tier and its current status. */
public final class TieredFundTier {
    private String code;
    private final String label;
    private String fiscalPeriod;
    private final boolean active;
    private final String region;
    private final String ownerId;
    private double minimum;
    private final double fxRate;
    private final Map<String, String> attributes;
    private final double cost;
    private final double exposure;
    private TieredFundTierStatus status;

    public TieredFundTier(
            String code,
            String label,
            String fiscalPeriod,
            boolean active,
            String region,
            String ownerId,
            double minimum,
            double fxRate,
            Map<String, String> attributes,
            double cost,
            double exposure,
            TieredFundTierStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.active = active;
        this.region = region;
        this.ownerId = ownerId;
        this.minimum = minimum;
        this.fxRate = fxRate;
        this.attributes = attributes;
        this.cost = cost;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public boolean isActive() {
        return active;
    }

    public String getRegion() {
        return region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCost() {
        return cost;
    }

    public double getExposure() {
        return exposure;
    }

    public TieredFundTierStatus getStatus() {
        return status;
    }

    public void setStatus(TieredFundTierStatus status) {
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

    public boolean canMoveTo(TieredFundTierStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == TieredFundTierStatus.RESOLVED || next == TieredFundTierStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TieredFundTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered fund tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveValue() {
        return Math.round((minimum + exposure) * 100.0) / 100.0;
    }

    public TieredFundTier copy() {
        return new TieredFundTier(
                code,
                label,
                fiscalPeriod,
                active,
                region,
                ownerId,
                minimum,
                fxRate,
                attributes,
                cost,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
