package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One manual amortization digest, with what the planners need to act on it. */
public final class ManualAmortizationDigest {
    private String code;
    private final String title;
    private String label;
    private final double floorValue;
    private final Map<String, String> attributes;
    private int attempts;
    private final boolean active;
    private final double taxRate;
    private final String currency;
    private final String timezone;
    private final String category;
    private ManualAmortizationDigestStatus status;

    public ManualAmortizationDigest(
            String code,
            String title,
            String label,
            double floorValue,
            Map<String, String> attributes,
            int attempts,
            boolean active,
            double taxRate,
            String currency,
            String timezone,
            String category,
            ManualAmortizationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.floorValue = floorValue;
        this.attributes = attributes;
        this.attempts = attempts;
        this.active = active;
        this.taxRate = taxRate;
        this.currency = currency;
        this.timezone = timezone;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public boolean isActive() {
        return active;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public ManualAmortizationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAmortizationDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualAmortizationDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualAmortizationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual amortization digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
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
        return Math.round(taxRate * floorValue * 100.0) / 100.0;
    }

    public ManualAmortizationDigest copy() {
        return new ManualAmortizationDigest(
                code,
                title,
                label,
                floorValue,
                attributes,
                attempts,
                active,
                taxRate,
                currency,
                timezone,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
