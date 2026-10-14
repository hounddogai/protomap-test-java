package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A adaptive bank statement record as the bank statement team keeps it. */
public final class AdaptiveBankStatementRecord {
    private final String code;
    private String name;
    private double minimum;
    private double discount;
    private final String entityCode;
    private final Map<String, String> attributes;
    private AdaptiveBankStatementRecordStatus status;

    public AdaptiveBankStatementRecord(
            String code,
            String name,
            double minimum,
            double discount,
            String entityCode,
            Map<String, String> attributes,
            AdaptiveBankStatementRecordStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.discount = discount;
        this.entityCode = entityCode;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public AdaptiveBankStatementRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveBankStatementRecordStatus status) {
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

    public boolean canMoveTo(AdaptiveBankStatementRecordStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AdaptiveBankStatementRecordStatus.STOPPED;
            }
            case WARMING -> {
                return next == AdaptiveBankStatementRecordStatus.DRAINING;
            }
            case READY -> {
                return next == AdaptiveBankStatementRecordStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveBankStatementRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive bank statement record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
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

    public double netLoad() {
        return Math.round(minimum * discount * 100.0) / 100.0;
    }

    public AdaptiveBankStatementRecord copy() {
        return new AdaptiveBankStatementRecord(code, name, minimum, discount, entityCode, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
