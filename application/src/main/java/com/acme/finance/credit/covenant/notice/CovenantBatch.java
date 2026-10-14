package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A covenant batch. Its code is unique within a tenant. */
public final class CovenantBatch {
    private String code;
    private final String label;
    private final int graceDays;
    private final int tenorDays;
    private String unit;
    private final Map<String, String> attributes;
    private final double principal;
    private int retries;
    private final String ownerId;
    private final double interestRate;
    private final double threshold;
    private CovenantBatchStatus status;

    public CovenantBatch(
            String code,
            String label,
            int graceDays,
            int tenorDays,
            String unit,
            Map<String, String> attributes,
            double principal,
            int retries,
            String ownerId,
            double interestRate,
            double threshold,
            CovenantBatchStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.tenorDays = tenorDays;
        this.unit = unit;
        this.attributes = attributes;
        this.principal = principal;
        this.retries = retries;
        this.ownerId = ownerId;
        this.interestRate = interestRate;
        this.threshold = threshold;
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

    public int getGraceDays() {
        return graceDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public CovenantBatchStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantBatchStatus status) {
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

    public boolean canMoveTo(CovenantBatchStatus next) {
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
                return next == CovenantBatchStatus.ARCHIVED;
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

    public void moveTo(CovenantBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant batch %s cannot move from %s to %s", code, status, next));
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

    public double effectiveValue() {
        return Math.round(((double) graceDays - threshold) * 100.0) / 100.0;
    }

    public CovenantBatch copy() {
        return new CovenantBatch(
                code,
                label,
                graceDays,
                tenorDays,
                unit,
                attributes,
                principal,
                retries,
                ownerId,
                interestRate,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
