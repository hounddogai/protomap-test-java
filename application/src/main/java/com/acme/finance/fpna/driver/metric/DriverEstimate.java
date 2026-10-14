package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a driver estimate and its current status. */
public final class DriverEstimate {
    private String code;
    private final String label;
    private final double exposure;
    private final boolean active;
    private final Map<String, String> attributes;
    private String fiscalPeriod;
    private final String costCenter;
    private final String contactEmail;
    private final String currency;
    private final String country;
    private final int sequence;
    private DriverEstimateStatus status;

    public DriverEstimate(
            String code,
            String label,
            double exposure,
            boolean active,
            Map<String, String> attributes,
            String fiscalPeriod,
            String costCenter,
            String contactEmail,
            String currency,
            String country,
            int sequence,
            DriverEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.active = active;
        this.attributes = attributes;
        this.fiscalPeriod = fiscalPeriod;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.currency = currency;
        this.country = country;
        this.sequence = sequence;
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

    public double getExposure() {
        return exposure;
    }

    public boolean isActive() {
        return active;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCountry() {
        return country;
    }

    public int getSequence() {
        return sequence;
    }

    public DriverEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(DriverEstimateStatus status) {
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

    public boolean canMoveTo(DriverEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DriverEstimateStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == DriverEstimateStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == DriverEstimateStatus.REOPENED || next == DriverEstimateStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == DriverEstimateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DriverEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "driver estimate", code);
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

    public double weightedLoad() {
        return Math.round(((double) sequence - exposure) * 100.0) / 100.0;
    }

    public DriverEstimate copy() {
        return new DriverEstimate(
                code,
                label,
                exposure,
                active,
                attributes,
                fiscalPeriod,
                costCenter,
                contactEmail,
                currency,
                country,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
