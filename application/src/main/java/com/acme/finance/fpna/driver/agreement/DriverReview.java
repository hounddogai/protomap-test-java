package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A driver review as the driver team keeps it. */
public final class DriverReview {
    private String code;
    private final String name;
    private final int retries;
    private double amount;
    private String label;
    private double ceiling;
    private final double minimum;
    private final Map<String, String> attributes;
    private String entityCode;
    private final String unit;
    private final String ledgerCode;
    private DriverReviewStatus status;

    public DriverReview(
            String code,
            String name,
            int retries,
            double amount,
            String label,
            double ceiling,
            double minimum,
            Map<String, String> attributes,
            String entityCode,
            String unit,
            String ledgerCode,
            DriverReviewStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.amount = amount;
        this.label = label;
        this.ceiling = ceiling;
        this.minimum = minimum;
        this.attributes = attributes;
        this.entityCode = entityCode;
        this.unit = unit;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getMinimum() {
        return minimum;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getUnit() {
        return unit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public DriverReviewStatus getStatus() {
        return status;
    }

    public void setStatus(DriverReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverReviewStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == DriverReviewStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == DriverReviewStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DriverReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "driver review", code);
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

    public double projectedExposure() {
        return Math.round(((double) retries + minimum) * 100.0) / 100.0;
    }

    public DriverReview copy() {
        return new DriverReview(
                code,
                name,
                retries,
                amount,
                label,
                ceiling,
                minimum,
                attributes,
                entityCode,
                unit,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
