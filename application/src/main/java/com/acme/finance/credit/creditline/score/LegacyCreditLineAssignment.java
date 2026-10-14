package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A legacy credit line assignment. Its code is unique within a tenant. */
public final class LegacyCreditLineAssignment {
    private final String code;
    private final String name;
    private final double ceiling;
    private final double taxRate;
    private final Map<String, String> attributes;
    private final double amount;
    private LegacyCreditLineAssignmentStatus status;

    public LegacyCreditLineAssignment(
            String code,
            String name,
            double ceiling,
            double taxRate,
            Map<String, String> attributes,
            double amount,
            LegacyCreditLineAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.taxRate = taxRate;
        this.attributes = attributes;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public LegacyCreditLineAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCreditLineAssignmentStatus status) {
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

    public boolean canMoveTo(LegacyCreditLineAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyCreditLineAssignmentStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LegacyCreditLineAssignmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCreditLineAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy credit line assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy credit line assignment", code);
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

    public double projectedTotal() {
        return Math.round((taxRate + ceiling) * 100.0) / 100.0;
    }

    public LegacyCreditLineAssignment copy() {
        return new LegacyCreditLineAssignment(code, name, ceiling, taxRate, attributes, amount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
