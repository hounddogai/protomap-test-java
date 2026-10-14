package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A adaptive cash position request as the cash position team keeps it. */
public final class AdaptiveCashPositionRequest {
    private String code;
    private final String label;
    private final double weight;
    private String description;
    private final Map<String, String> attributes;
    private double fxRate;
    private AdaptiveCashPositionRequestStatus status;

    public AdaptiveCashPositionRequest(
            String code,
            String label,
            double weight,
            String description,
            Map<String, String> attributes,
            double fxRate,
            AdaptiveCashPositionRequestStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.description = description;
        this.attributes = attributes;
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

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public AdaptiveCashPositionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCashPositionRequestStatus status) {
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

    public boolean canMoveTo(AdaptiveCashPositionRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveCashPositionRequestStatus.VALIDATED || next == AdaptiveCashPositionRequestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == AdaptiveCashPositionRequestStatus.RETIRED;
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

    public void moveTo(AdaptiveCashPositionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive cash position request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double adjustedTotal() {
        return Math.round(fxRate * weight * 100.0) / 100.0;
    }

    public AdaptiveCashPositionRequest copy() {
        return new AdaptiveCashPositionRequest(code, label, weight, description, attributes, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
